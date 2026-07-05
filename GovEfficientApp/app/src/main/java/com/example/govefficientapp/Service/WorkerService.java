package com.example.govefficientapp.Service;

import com.example.govefficientapp.Model.AssignmentDAO.Assignment;
import com.example.govefficientapp.Model.AssignmentDAO.AssignmentDAOInterface;
import com.example.govefficientapp.Model.MaintenanceReportDAO.MaintenanceReportDAOInterface;
import com.example.govefficientapp.Model.MaintenanceReportDAO.ReportStatus;
import java.util.List;

/**
 * Service layer orchestrating worker-related operations, including
 * marking assignments complete and updating corresponding report states.
 * <p>
 * Delegates persistence and state transition logic to DAO layers
 * and maintains search index consistency via SearchService.
 * @author Boliang Liu
 */
public class WorkerService {
    /**
     * DAO interface for performing maintenance report persistence and state changes.
     */
    private final MaintenanceReportDAOInterface maintenanceReportDAOInterface;
    /**
     * DAO interface for managing assignment creation, retrieval, and status updates.
     */
    private final AssignmentDAOInterface assignmentDAO;
    /**
     * Service responsible for updating and querying the search index for reports.
     */
    private final SearchService searchService;

    /**
     * Constructs a WorkerService with required DAO interfaces and search service.
     *
     * @param maintenanceReportDAOInterface DAO for maintaining report lifecycle operations
     * @param assignmentDAO                 DAO for handling assignment lifecycle operations
     * @param searchService                 service for indexing and querying reports
     */
    public WorkerService(MaintenanceReportDAOInterface maintenanceReportDAOInterface,
                         AssignmentDAOInterface assignmentDAO,
                         SearchService searchService) {
        this.maintenanceReportDAOInterface = maintenanceReportDAOInterface;
        this.assignmentDAO = assignmentDAO;
        this.searchService = searchService;
    }

    /**
     * Marks a specific assignment as completed by the given worker.
     * If all assignments for the report are completed, automatically
     * updates the report status to DONE and refreshes the search index.
     *
     * @param assignmentID the unique identifier of the assignment to mark done
     * @param reportID     the unique identifier of the associated maintenance report
     * @param workerID     the unique identifier of the worker completing the assignment
     * @return true once the assignment and any cascading report update succeed
     */
    public boolean markAssignmentAsDone(int assignmentID, int reportID, int workerID) {
        assignmentDAO.markAssignmentAsDone(assignmentID, workerID);
        // If all tasks for this assignment are completed, archive and refresh index
        if (assignmentDAO.allDone(assignmentID)) {
            // Update search index before changing state
            searchService.updateTree(
                    maintenanceReportDAOInterface.getReport(reportID)
            );
            maintenanceReportDAOInterface.changeReportState(
                    reportID,
                    ReportStatus.DONE
            );
        }
        return true;
    }

    /**
     * Retrieves all ongoing assignments assigned to a specific worker.
     * Ongoing assignments are those not yet marked as completed.
     *
     * @param workerID unique identifier of the worker
     * @return list of Assignment instances currently in progress for that worker
     */
    public List<Assignment> getOngoingAssignmentsByWorker(int workerID) {
        return assignmentDAO.getOngoingAssignmentsByWorker(workerID);
    }

    /**
     * Retrieves all completed assignments for a specific worker.
     * Completed assignments are those marked done in the system.
     *
     * @param workerID unique identifier of the worker
     * @return list of Assignment instances that have been completed by the worker
     */
    public List<Assignment> getFinishedAssignments(int workerID) {
        return assignmentDAO.getFinishedAssignmentsByWorker(workerID);
    }
}