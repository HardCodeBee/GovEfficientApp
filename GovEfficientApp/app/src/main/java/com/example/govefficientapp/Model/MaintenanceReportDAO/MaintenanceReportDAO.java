package com.example.govefficientapp.Model.MaintenanceReportDAO;

import android.content.Context;
import android.content.res.AssetManager;

import com.example.govefficientapp.Model.UserDAO.User;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonDeserializer;
import com.google.gson.reflect.TypeToken;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;

/**
 * In-memory DAO implementation for managing MaintenanceReport entities.
 * <p>
 * Supports submission, state transitions, and various query operations,
 * with separate indices for active and historical reports loaded from JSON.
 * @author Boliang Liu
 */
public class MaintenanceReportDAO implements MaintenanceReportDAOInterface {
    /**
     * Active reports keyed by report ID (excluding DONE and REJECTED states).
     */
    private final HashMap<Integer, MaintenanceReport> maintenanceReportMap;

    /**
     * Historical reports (DONE or REJECTED), loaded at initialization or when moved.
     */
    private final HashMap<Integer, MaintenanceReport> maintenanceReportHistoryMap;

    /**
     * IDs of reports currently in SUBMITTED status.
     */
    private final LinkedHashSet<Integer> submittedMaintenanceReports;

    /**
     * IDs of reports currently in APPROVED status.
     */
    private final LinkedHashSet<Integer> approvedMaintenanceReports;

    /**
     * IDs of reports currently in WORKING status.
     */
    private final LinkedHashSet<Integer> MaintenanceReportsOnWorking;

    /**
     * Maps each citizen (user) ID to their submitted report IDs.
     */
    private final HashMap<Integer, ArrayList<Integer>> reportForEachUser;

    /**
     * Constructs the DAO, initializes in-memory indices, and loads historical reports.
     *
     * @param context Android Context for loading 'report.json'; if null, history is empty
     */
    public MaintenanceReportDAO(Context context) {
        this.maintenanceReportMap = new HashMap<>();
        this.submittedMaintenanceReports = new LinkedHashSet<>();
        this.approvedMaintenanceReports = new LinkedHashSet<>();
        this.MaintenanceReportsOnWorking = new LinkedHashSet<>();
        this.reportForEachUser = new HashMap<>();
        this.maintenanceReportHistoryMap = loadReportHistoryFromJSON(context);
    }

    /**
     * Loads historical reports (DONE or REJECTED) from a JSON asset file.
     * Uses a LocalDate adapter to parse ISO dates into LocalDateTime at start-of-day.
     *
     * @param context Android Context to access assets; may be null
     * @return a map of reportId to MaintenanceReport for history
     */
    public static HashMap<Integer, MaintenanceReport> loadReportHistoryFromJSON(Context context) {
        HashMap<Integer, MaintenanceReport> reportMap = new HashMap<>();
        if (context == null) return reportMap;

        try {
            AssetManager assetManager = context.getAssets();
            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(assetManager.open("report.json"))
            );

            Gson gson = new GsonBuilder()
                    .registerTypeAdapter(LocalDateTime.class,
                            (JsonDeserializer<LocalDateTime>) (json, type, jsonCtx) ->
                                    LocalDate.parse(json.getAsString()).atStartOfDay()
                    )
                    .create();

            List<MaintenanceReport> reports = gson.fromJson(
                    reader,
                    new TypeToken<List<MaintenanceReport>>() {}.getType()
            );

            for (MaintenanceReport rpt : reports) {
                reportMap.put(rpt.getReportId(), rpt);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return reportMap;
    }

    /**
     * Submits a new report in SUBMITTED status and indexes it by citizen.
     *
     * @param report the MaintenanceReport to store (must have status SUBMITTED)
     * @return true if stored successfully
     */
    @Override
    public boolean submitReport(MaintenanceReport report) {
        assert report.getCurrentStatus() == ReportStatus.SUBMITTED;

        int reportId = report.getReportId();
        maintenanceReportMap.put(reportId, report);
        submittedMaintenanceReports.add(reportId);

        int submitterID = report.getSubmitterID();
        reportForEachUser
                .computeIfAbsent(submitterID, k -> new ArrayList<>())
                .add(reportId);

        return true;
    }

    /**
     * Transitions a report to a new status if the move is valid,
     * updating indices and moving to history when DONE or REJECTED.
     *
     * @param reportID     the ID of the report to update
     * @param targetStatus the desired status to transition to
     * @return true if transition applied; false if invalid
     */
    @Override
    public boolean changeReportState(int reportID, ReportStatus targetStatus) {
        MaintenanceReport curReport = maintenanceReportMap.get(reportID);
        assert curReport != null;

        ReportStatus current = curReport.getCurrentStatus();
        switch (current) {
            case SUBMITTED:
                if (targetStatus == ReportStatus.APPROVED) {
                    submittedMaintenanceReports.remove(reportID);
                    approvedMaintenanceReports.add(reportID);
                    curReport.setCurrentStatus(targetStatus);
                    return true;
                }
                if (targetStatus == ReportStatus.REJECTED) {
                    submittedMaintenanceReports.remove(reportID);
                    curReport.setCurrentStatus(targetStatus);
                    transferToHistoryMap(curReport);
                    return true;
                }
                return false;

            case APPROVED:
                if (targetStatus == ReportStatus.WORKING) {
                    approvedMaintenanceReports.remove(reportID);
                    MaintenanceReportsOnWorking.add(reportID);
                    curReport.setCurrentStatus(targetStatus);
                    return true;
                }
                return false;

            case WORKING:
                if (targetStatus == ReportStatus.DONE) {
                    MaintenanceReportsOnWorking.remove(reportID);
                    curReport.setCurrentStatus(targetStatus);
                    transferToHistoryMap(curReport);
                    return true;
                }
                return false;

            default:
                return false;
        }
    }

    /**
     * Moves a completed or rejected report to the history map,
     * reassigning its ID and updating user indices if needed.
     *
     * @param maintenanceReport the report being archived
     */
    public void transferToHistoryMap(MaintenanceReport maintenanceReport) {
        int oldReportId = maintenanceReport.getReportId();
        maintenanceReportMap.remove(oldReportId);

        int newReportId = maintenanceReportHistoryMap.size();
        maintenanceReport.setReportId(newReportId);

        int userId = maintenanceReport.getSubmitterID();
        List<Integer> reportList = reportForEachUser.get(userId);
        if (reportList != null) {
            reportList.replaceAll(n -> n == oldReportId ? newReportId : n);
        }



        maintenanceReportHistoryMap.put(newReportId, maintenanceReport);
    }

    /**
     * Retrieves all reports currently in WORKING status.
     *
     * @return list of active working reports
     */
    @Override
    public List<MaintenanceReport> getAllWorkingReport() {
        List<MaintenanceReport> result = new ArrayList<>();
        for (Integer id : MaintenanceReportsOnWorking) {
            MaintenanceReport rpt = maintenanceReportMap.get(id);
            if (rpt != null) result.add(rpt);
        }
        return result;
    }

    /**
     * Retrieves all active reports, regardless of status.
     * Alias for debugging or full dump.
     *
     * @return list of all active MaintenanceReport instances
     */
    @Override
    public List<MaintenanceReport> getAllOngoingReport() {
        return new ArrayList<>(maintenanceReportMap.values());
    }

    /**
     * Retrieves all historical reports (DONE and REJECTED).
     *
     * @return list of archived MaintenanceReport instances
     */
    @Override
    public List<MaintenanceReport> getAllFinishedReport() {
        return new ArrayList<>(maintenanceReportHistoryMap.values());
    }

    /**
     * Retrieves a report by ID, checking active first, then history.
     *
     * @param reportId the ID of the report
     * @return the MaintenanceReport or null if not found
     */
    @Override
    public MaintenanceReport getReport(int reportId) {
        MaintenanceReport rpt = maintenanceReportMap.get(reportId);
        return (rpt != null) ? rpt : maintenanceReportHistoryMap.get(reportId);
    }

    /**
     * Retrieves all submitted (but not yet approved) reports.
     *
     * @return list of SUBMITTED MaintenanceReport objects
     */
    @Override
    public List<MaintenanceReport> getAllSubmittedReports() {
        List<MaintenanceReport> result = new ArrayList<>();
        for (Integer id : submittedMaintenanceReports) {
            MaintenanceReport rpt = getReport(id);
            if (rpt != null) result.add(rpt);
        }
        return result;
    }

    /**
     * Retrieves all approved (but not yet working) reports.
     *
     * @return list of APPROVED MaintenanceReport objects
     */
    @Override
    public List<MaintenanceReport> getAllApprovedReports() {
        List<MaintenanceReport> result = new ArrayList<>();
        for (Integer id : approvedMaintenanceReports) {
            MaintenanceReport rpt = maintenanceReportMap.get(id);
            if (rpt != null) result.add(rpt);
        }
        return result;
    }

    /**
     * Finds all reports submitted by a particular citizen.
     *
     * @param citizenID the user ID of the citizen
     * @return list of MaintenanceReport objects they submitted
     */
    @Override
    public List<MaintenanceReport> findReportByCitizen(int citizenID) {
        ArrayList<MaintenanceReport> output = new ArrayList<>();
        List<Integer> reportIds = reportForEachUser.get(citizenID);
        if (reportIds == null) return output;

        for (int id : reportIds) {
            output.add(getReport(id));
        }
        return output;
    }

    /**
     * Creates a new MaintenanceReport instance in SUBMITTED status.
     * Does not persist; call submitReport() to store.
     *
     * @param user        the submitting User
     * @param issueType   category of the reported issue
     * @param description issue description text
     * @param latitude    GPS latitude of the issue
     * @param longitude   GPS longitude of the issue
     * @return a new MaintenanceReport ready for submission
     */
    @Override
    public MaintenanceReport createAReport(User user,
                                           IssueType issueType,
                                           String description,
                                           double latitude,
                                           double longitude) {
        int newReportId = maintenanceReportMap.size();
        return new MaintenanceReport(
                newReportId,
                user.getUserId(),
                issueType,
                description,
                LocalDateTime.now(),
                ReportStatus.SUBMITTED,
                latitude,
                longitude
        );
    }

    /**
     * Exposes the full history map (DONE + REJECTED) for external use.
     *
     * @return the internal history map of reports
     */
    @Override
    public HashMap<Integer, MaintenanceReport> getMaintenanceReportHistoryMap() {
        return maintenanceReportHistoryMap;
    }
}
