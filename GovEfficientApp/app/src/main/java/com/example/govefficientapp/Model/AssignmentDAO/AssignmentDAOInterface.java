package com.example.govefficientapp.Model.AssignmentDAO;

import com.example.govefficientapp.Model.MaintenanceReportDAO.MaintenanceReport;

import java.util.ArrayList;
import java.util.List;

/**
 * Interface defining CRUD and query operations for Assignment entities.
 * <p>
 * Provides methods to check completion status, create, persist,
 * and retrieve assignments by worker or report.
 * @author Boliang Liu
 */
public interface AssignmentDAOInterface {

    /**
     * Checks if all assignments linked to a specific maintenance report are completed.
     *
     * @param reportID the unique identifier of the maintenance report
     * @return true if every assignment under this report has all workers marked DONE;
     *         false if any assignment is incomplete or report has no assignments
     */
    boolean allDone(int reportID);

    /**
     * Persists a new Assignment in the DAO’s storage, associating it with its report and workers.
     *
     * @param assignment the Assignment object to add
     * @return true if the assignment was successfully added; false otherwise
     */
    boolean addNewAssignment(Assignment assignment);

    /**
     * Marks an individual worker’s portion of an assignment as complete.
     *
     * @param assignmentID the identifier of the assignment to update
     * @param workerID     the identifier of the worker completing their task
     */
    void markAssignmentAsDone(int assignmentID, int workerID);

    /**
     * Retrieves an Assignment by its unique ID.
     *
     * @param assignmentID the unique identifier of the assignment
     * @return the Assignment object if found; null otherwise
     */
    Assignment getAssignmentByAssignmentID(int assignmentID);

    /**
     * Fetches all assignments for a worker that are currently in progress.
     *
     * @param workerId the user ID of the worker
     * @return a List of Assignment objects with status IN_PROGRESS for this worker;
     *         returns an empty List if none found
     */
    List<Assignment> getOngoingAssignmentsByWorker(int workerId);

    /**
     * Fetches all assignments for a worker that have been completed.
     *
     * @param workerId the user ID of the worker
     * @return a List of Assignment objects with status DONE for this worker;
     *         returns an empty List if none found
     */
    List<Assignment> getFinishedAssignmentsByWorker(int workerId);

    /**
     * Constructs a new Assignment instance (unpersisted) linking workers to a report.
     * All workers start with an initial status of IN_PROGRESS.
     *
     * @param workerIDList  list of worker user IDs to assign
     * @param instruction   textual instructions for the assignment task
     * @param report        the MaintenanceReport to associate with this assignment
     * @param coordinatorId user ID of the coordinator creating the assignment
     * @return a new Assignment object, not yet stored in persistent or in-memory DAO
     */
    Assignment createAssignment(
            ArrayList<Integer> workerIDList,
            String instruction,
            MaintenanceReport report,
            int coordinatorId
    );
}