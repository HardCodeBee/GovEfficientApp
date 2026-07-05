package com.example.govefficientapp.Utils;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;

import com.example.govefficientapp.Facade.AppFacade;
import com.example.govefficientapp.Model.DataRepository;
import com.example.govefficientapp.Model.MaintenanceReportDAO.IssueType;
import com.example.govefficientapp.Model.UserDAO.User;
import com.example.govefficientapp.Model.MaintenanceReportDAO.MaintenanceReport;

import android.content.res.AssetManager;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;

/**
 * Manages simulated data streams for reports and assignments based on user roles.
 * <p>
 * This class periodically generates maintenance reports (for citizens/coordinators)
 * or assignments (for workers) using a Handler on the main thread.
 * It reads sample descriptions and instructions from asset files to simulate realistic data.
 * @author Boliang Liu
 */
public class DataStreamManager {
    /** Interval between generated maintenance reports in milliseconds. */
    private static final long REPORT_INTERVAL_MS     = TimeUnit.SECONDS.toMillis(10);
    /** Interval between generated assignments in milliseconds. */
    private static final long ASSIGNMENT_INTERVAL_MS = TimeUnit.SECONDS.toMillis(10);

    /** Handler for scheduling simulation tasks on the main Looper. */
    private final Handler handler = new Handler(Looper.getMainLooper());
    /** Facade providing simplified interfaces for report submission and assignment. */
    private AppFacade facade = null;

    /** Filename for the report descriptions asset. */
    private static final String DESCRIPTION_FILE = "description.txt";
    /** Filename for the task instructions asset. */
    private static final String INSTRUCTION_FILE = "instructions.txt";
    /** Random generator for selecting types and messages. */
    private static final Random RANDOM = new Random();

    /** In-memory list of sample report descriptions. */
    private ArrayList<String> descriptions;
    /** In-memory list of sample assignment instructions. */
    private ArrayList<String> instructions;
    /** All possible issue types used for simulated report generation. */
    private final ArrayList<IssueType> issueTypes;

    /** List of all citizen users in the system. */
    private List<User> citizenList;
    /** List of all worker users in the system. */
    private List<User> workerList;
    /** List of all coordinator users in the system. */
    private List<User> coordinatorList;

    /** Central repository providing access to DAOs and current session info. */
    private DataRepository dataRepository;

    /**
     * Constructs a DataStreamManager and loads necessary assets and user lists.
     *
     * @param context         Android context for asset access.
     * @param dataRepository  Repository providing DAOs and configuration.
     */
    public DataStreamManager(Context context, DataRepository dataRepository) {
        this.dataRepository = dataRepository;

        // Initialize the full set of issue types
        issueTypes = new ArrayList<>(Arrays.asList(IssueType.values()));

        // Load sample texts from assets for variety in generated data
        descriptions = readLinesFromAssets(context, DESCRIPTION_FILE);
        instructions = readLinesFromAssets(context, INSTRUCTION_FILE);

        // Retrieve user lists from the repository
        citizenList = dataRepository.getUserDAO().getAllCitizen();
        workerList = dataRepository.getUserDAO().getAllWorker();
        coordinatorList = dataRepository.getUserDAO().getAllCoordinator();
    }

    /**
     * Starts the appropriate data stream based on the current user's role.
     * Chooses between report generation or assignment creation logic.
     */
    public void start() {
        if (dataRepository.isDataStream()) {
            switch (dataRepository.getCurrentLoginUser().getRole()) {
                case COORDINATOR:
                    handler.post(generatorForCoordinator);
                    break;
                case WORKER:
                    handler.post(generatorForWorker);
                    break;
                case CITIZEN:
                    handler.post(generatorForCitizen);
                default:
                    // No action for undefined roles
                    break;
            }
        }
    }

    /**
     * Stops all running simulation streams by removing callbacks.
     */
    public void stop() {
        handler.removeCallbacks(generatorForCoordinator);
        handler.removeCallbacks(generatorForCitizen);
        handler.removeCallbacks(generatorForWorker);
    }

    /**
     * Runnable to simulate citizens submitting new maintenance reports periodically.
     * Uses the current login user as the report submitter.
     */
    private final Runnable generatorForCitizen = new Runnable() {
        @Override
        public void run() {
            facade.citizenSubmitReport(
                    dataRepository.getCurrentLoginUser(),
                    issueTypes.get(RANDOM.nextInt(issueTypes.size())),
                    descriptions.get(RANDOM.nextInt(descriptions.size())),
                    randomDouble(-35.35, -35.25),
                    randomDouble(149.05, 149.20)
            );

            // Schedule next report
            handler.postDelayed(this, REPORT_INTERVAL_MS);
        }
    };

    /**
     * Runnable to simulate a coordinator receiving and forwarding citizen reports.
     * Picks a random citizen to submit a report on behalf of.
     */
    private final Runnable generatorForCoordinator = new Runnable() {
        @Override
        public void run() {
            facade.citizenSubmitReport(
                    citizenList.get(RANDOM.nextInt(citizenList.size())),
                    issueTypes.get(RANDOM.nextInt(issueTypes.size())),
                    descriptions.get(RANDOM.nextInt(descriptions.size())),
                    randomDouble(-35.35, -35.25),
                    randomDouble(149.05, 149.20)
            );

            // Schedule next simulated submission
            handler.postDelayed(this, REPORT_INTERVAL_MS);
        }
    };

    /**
     * Runnable to simulate a worker receiving assignments based on new reports.
     * Generates a new report first, then assigns it to the current worker.
     */
    private final Runnable generatorForWorker = new Runnable() {
        @Override
        public void run() {
            // Submit a fresh report from a random citizen
            int submittedReportId = facade.citizenSubmitReport(
                    citizenList.get(RANDOM.nextInt(citizenList.size())),
                    issueTypes.get(RANDOM.nextInt(issueTypes.size())),
                    descriptions.get(RANDOM.nextInt(descriptions.size())),
                    randomDouble(-35.35, -35.25),
                    randomDouble(149.05, 149.20)
            );

            // Retrieve the newly created report
            MaintenanceReport submittedReport = dataRepository
                    .getMaintenanceReportDAOInterface()
                    .getReport(submittedReportId);

            // Coordinator assigns the report to this worker with instructions
            facade.coordinatorAssignWorkToWorks(
                    coordinatorList.get(RANDOM.nextInt(coordinatorList.size())),
                    submittedReport,
                    List.of(dataRepository.getCurrentLoginUser()),
                    instructions.get(RANDOM.nextInt(instructions.size()))
            );

            // Schedule next assignment generation
            handler.postDelayed(this, ASSIGNMENT_INTERVAL_MS);
        }
    };

    /**
     * Reads all lines from a given asset file into a list.
     *
     * @param context   Android context for asset access
     * @param assetName name of the file in the assets folder
     * @return list of lines, or empty list on error
     */
    private static ArrayList<String> readLinesFromAssets(Context context, String assetName) {
        ArrayList<String> lines = new ArrayList<>();
        AssetManager am = context.getAssets();
        try (InputStream is = am.open(assetName);
             BufferedReader br = new BufferedReader(new InputStreamReader(is))) {
            String line;
            while ((line = br.readLine()) != null) {
                lines.add(line);
            }
        } catch (IOException e) {
            e.printStackTrace(); // Log or handle error appropriately
        }
        return lines;
    }

    /**
     * Generates a random double value within the specified range.
     *
     * @param min lower bound (inclusive)
     * @param max upper bound (exclusive)
     * @return random double between min (inclusive) and max (exclusive)
     */
    private static double randomDouble(double min, double max) {
        return min + RANDOM.nextDouble() * (max - min);
    }

    /**
     * Sets the AppFacade used for delegating report and assignment operations.
     * Must be called before starting the data stream.
     *
     * @param appFacade facade instance linking to business logic
     */
    public void setFacade(AppFacade appFacade) {
        this.facade = appFacade;
    }
}
