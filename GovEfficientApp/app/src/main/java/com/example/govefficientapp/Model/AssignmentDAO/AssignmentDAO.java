package com.example.govefficientapp.Model.AssignmentDAO;

import static com.example.govefficientapp.Model.AssignmentDAO.AssignmentStatus.DONE;

import android.content.Context;
import android.content.res.AssetManager;

import com.example.govefficientapp.Model.MaintenanceReportDAO.MaintenanceReport;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

/**
 * In-memory Data Access Object (DAO) for managing Assignment entities.
 * <p>
 * Provides CRUD-like operations, status queries per worker, and loads initial data
 * from a JSON asset file.
 * @author Boliang Liu
 */
public class AssignmentDAO implements AssignmentDAOInterface {
    /**
     * Maps assignment IDs to Assignment objects for fast retrieval and updates.
     */
    private final Map<Integer, Assignment> assignmentMap;

    /**
     * Maps each worker ID to the set of assignment IDs they are assigned to.
     * Using LinkedHashSet preserves insertion order when querying assignments.
     */
    private final HashMap<Integer, LinkedHashSet<Integer>> assignmentsForEachWorker;

    /**
     * Constructs an empty AssignmentDAO and attempts to load persisted assignments
     * from the 'assignment.json' asset file.
     *
     * @param context Android Context used to access application assets. May be null
     *                (in which case no loading occurs).
     */
    public AssignmentDAO(Context context) {
        this.assignmentsForEachWorker = new HashMap<>();
        this.assignmentMap = new HashMap<>();
        loadAssignmentsFromJSON(context);
    }

    /**
     * Determines if all workers on a given assignment have completed their tasks.
     *
     * @param assignmentID the unique identifier of the assignment to check
     * @return true if the assignment exists and all of its worker statuses are DONE;
     *         false if not found or if any status is not DONE.
     */
    @Override
    public boolean allDone(int assignmentID) {
        Assignment assignment = assignmentMap.get(assignmentID);
        return assignment != null && assignment.isDone();
    }

    /**
     * Persists a new Assignment in-memory and indexes it under each worker who is
     * assigned to the task.
     *
     * @param assignment the Assignment object to add
     * @return true if added successfully (always true in this implementation)
     */
    @Override
    public boolean addNewAssignment(Assignment assignment) {
        int assignmentID = assignment.getAssignmentId();
        ArrayList<Integer> workerIDList = assignment.getWorkerIdList();

        // Store the Assignment in the primary map
        assignmentMap.put(assignmentID, assignment);

        // Index this assignment under each worker’s ID
        for (int workerID : workerIDList) {
            assignmentsForEachWorker
                    .computeIfAbsent(workerID, k -> new LinkedHashSet<>())
                    .add(assignmentID);
        }
        return true;
    }

    /**
     * Marks the work of a specific worker on an assignment as DONE.
     * Internally updates the Assignment’s status list.
     *
     * @param assignmentID the ID of the assignment to update
     * @param workerID the ID of the worker who completed their task
     */
    @Override
    public void markAssignmentAsDone(int assignmentID, int workerID) {
        Assignment assignment = assignmentMap.get(assignmentID);
        if (assignment != null) {
            assignment.setAssignmentStatus(workerID, DONE);
        }
    }

    /**
     * Retrieves an Assignment by its unique ID.
     *
     * @param assignmentId the ID of the desired assignment
     * @return the corresponding Assignment, or null if not found
     */
    @Override
    public Assignment getAssignmentByAssignmentID(int assignmentId) {
        return assignmentMap.get(assignmentId);
    }

    /**
     * Gets all currently in-progress assignments for a given worker.
     *
     * @param workerId the worker’s user ID
     * @return list of Assignment objects where the worker’s status is IN_PROGRESS;
     *         empty list if none or if the worker has no assignments.
     */
    @Override
    public List<Assignment> getOngoingAssignmentsByWorker(int workerId) {
        List<Assignment> output = new ArrayList<>();
        LinkedHashSet<Integer> assignmentIds = assignmentsForEachWorker.get(workerId);
        if (assignmentIds == null) {
            return output;
        }

        // Filter assignments by IN_PROGRESS status for this worker
        for (Integer id : assignmentIds) {
            Assignment assignment = assignmentMap.get(id);
            if (assignment == null) continue;

            AssignmentStatus status = assignment.getAssignmentStatusByWorkerId(workerId);
            if (status == AssignmentStatus.IN_PROGRESS) {
                output.add(assignment);
            }
        }
        return output;
    }

    /**
     * Gets all completed assignments for a given worker.
     *
     * @param workerId the worker’s user ID
     * @return list of Assignment objects where the worker’s status is DONE;
     *         empty list if none or if the worker has no assignments.
     */
    @Override
    public List<Assignment> getFinishedAssignmentsByWorker(int workerId) {
        List<Assignment> output = new ArrayList<>();
        LinkedHashSet<Integer> assignmentIds = assignmentsForEachWorker.get(workerId);
        if (assignmentIds == null) {
            return output;
        }

        // Filter assignments by DONE status for this worker
        for (Integer id : assignmentIds) {
            Assignment assignment = assignmentMap.get(id);
            if (assignment == null) continue;

            AssignmentStatus status = assignment.getAssignmentStatusByWorkerId(workerId);
            if (status == AssignmentStatus.DONE) {
                output.add(assignment);
            }
        }
        return output;
    }

    /**
     * Creates a new Assignment instance with initial IN_PROGRESS status for all workers.
     * Does not persist: call addNewAssignment() to save it in-memory.
     *
     * @param workerIDList  list of worker IDs to assign
     * @param instruction   textual instructions for the task
     * @param report        the MaintenanceReport to link
     * @param coordinatorId ID of the coordinator creating the assignment
     * @return a new Assignment object ready to be persisted
     */
    @Override
    public Assignment createAssignment(ArrayList<Integer> workerIDList,
                                       String instruction,
                                       MaintenanceReport report,
                                       int coordinatorId) {
        // Initialize all statuses to IN_PROGRESS
        ArrayList<AssignmentStatus> statusList =
                new ArrayList<>(Collections.nCopies(workerIDList.size(), AssignmentStatus.IN_PROGRESS));

        int newAssignmentId = assignmentMap.size();
        LocalDateTime now = LocalDateTime.now();
        return new Assignment(newAssignmentId,
                report,
                coordinatorId,
                workerIDList,
                statusList,
                now,
                instruction);
    }

    /**
     * Loads Assignment data from a JSON asset file (assignment.json) using Gson.
     * Registers a type adapter for LocalDateTime (ISO-8601) parsing. On error,
     * prints a stack trace (consider replacing with proper logging).
     *
     * @param context Android Context for asset retrieval; if null, loading is skipped
     */
    public void loadAssignmentsFromJSON(Context context) {
        if (context == null) return;

        try {
            AssetManager assetManager = context.getAssets();
            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(assetManager.open("assignment.json"))
            );

            // Configure Gson to parse ISO-8601 LocalDateTime strings
            Gson gson = new GsonBuilder()
                    .registerTypeAdapter(LocalDateTime.class,
                            (com.google.gson.JsonDeserializer<LocalDateTime>)
                                    (json, type, jsonCtx) -> LocalDateTime.parse(json.getAsString()))
                    .create();

            // Deserialize JSON array into List<Assignment>
            List<Assignment> assignments = gson.fromJson(
                    reader,
                    new TypeToken<List<Assignment>>(){}.getType()
            );

            // Index each loaded assignment as if addNewAssignment() were called
            for (Assignment a : assignments) {
                assignmentMap.put(a.getAssignmentId(), a);
            }
        } catch (Exception e) {
            e.printStackTrace();  // TODO: replace with Timber or Log.e for production
        }
    }
}
