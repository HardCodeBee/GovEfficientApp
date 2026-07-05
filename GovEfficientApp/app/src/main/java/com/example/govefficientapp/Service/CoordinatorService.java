package com.example.govefficientapp.Service;

import com.example.govefficientapp.Model.AssignmentDAO.Assignment;
import com.example.govefficientapp.Model.MaintenanceReportDAO.MaintenanceReport;
import com.example.govefficientapp.Model.MaintenanceReportDAO.MaintenanceReportDAOInterface;
import com.example.govefficientapp.Model.MaintenanceReportDAO.ReportStatus;
import com.example.govefficientapp.Model.AssignmentDAO.AssignmentDAOInterface;
import com.example.govefficientapp.Model.UserDAO.User;
import com.example.govefficientapp.Model.UserDAO.UserDAOInterface;

import java.util.List;
import java.util.ArrayList;

/**
 * Service layer for coordinator operations related to maintenance reports and assignments.
 * Provides methods to assign work, approve or reject reports, and fetch report listings.
 * @author Boliang Liu
 */
public class CoordinatorService {
    /** DAO interface for managing maintenance report persistence and status changes */
    private final MaintenanceReportDAOInterface maintenanceReportDAOInterface;
    /** DAO interface for managing assignment creation and persistence */
    private final AssignmentDAOInterface assignmentDAO;

    private final UserDAOInterface userDAO;

    private final SearchService searchService;

    /**
     * Constructs a CoordinatorService with the given DAOs.
     *
     * @param maintenanceReportDAOInterface DAO for report operations
     * @param assignmentDAO                 DAO for assignment operations
     */
    public CoordinatorService(MaintenanceReportDAOInterface maintenanceReportDAOInterface,
                              AssignmentDAOInterface assignmentDAO, UserDAOInterface userDAO, SearchService searchService) {
        this.maintenanceReportDAOInterface = maintenanceReportDAOInterface;
        this.assignmentDAO = assignmentDAO;
        this.userDAO = userDAO;
        this.searchService = searchService;
    }

    /**
     * Assigns work to a list of workers for a specific report.
     * This method updates the report status to WORKING and persists the new assignment.
     *
     * @param reportID   identifier of the report to assign work for
     * @param assignment assignment object containing worker IDs and instructions
     * @return true if the assignment was successfully added; false otherwise
     */
    public boolean assignWorkToWorkers(int reportID, Assignment assignment) {
        maintenanceReportDAOInterface.changeReportState(reportID, ReportStatus.WORKING);
        return assignmentDAO.addNewAssignment(assignment);
    }

    /**
     * Retrieves all maintenance reports that are in the SUBMITTED status.
     *
     * @return list of submitted MaintenanceReport objects
     */
    public List<MaintenanceReport> getAllSubmittedReports() {
        return maintenanceReportDAOInterface.getAllSubmittedReports();
    }

    /**
     * Retrieves all maintenance reports that have been approved by the coordinator.
     *
     * @return list of approved MaintenanceReport objects
     */
    public List<MaintenanceReport> getAllApprovedReports() {
        return maintenanceReportDAOInterface.getAllApprovedReports();
    }

    /**
     * Creates a new Assignment object linking workers to a report with instructions.
     *
     * @param workerIDList list of worker user IDs to assign tasks to
     * @param instruction  textual instructions for the assignment
     * @param reportID     identifier of the report to attach the assignment
     * @param coordinatorId identifier of the coordinator creating the assignment
     * @return a new Assignment instance ready for persistence
     */
    public Assignment createAssignment(ArrayList<Integer> workerIDList,
                                       String instruction,
                                       int reportID,
                                       int coordinatorId) {
        MaintenanceReport report = maintenanceReportDAOInterface.getReport(reportID);
        return assignmentDAO.createAssignment(workerIDList, instruction, report, coordinatorId);
    }

    /**
     * Approves a submitted maintenance report, changing its status to APPROVED.
     *
     * @param reportID identifier of the report to approve
     * @return true if the status change was successful; false otherwise
     */
    public boolean approveReport(int reportID) {
        return maintenanceReportDAOInterface.changeReportState(reportID, ReportStatus.APPROVED);
    }

    /**
     * Rejects a submitted maintenance report, changing its status to REJECTED.
     *
     * @param reportID identifier of the report to reject
     * @return true if the status change was successful; false otherwise
     */
    public boolean rejectReport(int reportID) {
        searchService.updateTree(maintenanceReportDAOInterface.getReport(reportID));
        return maintenanceReportDAOInterface.changeReportState(reportID, ReportStatus.REJECTED);
    }

    public List<User> getAllWorker() {
        return userDAO.getAllWorker();
    }

    public List<MaintenanceReport> getAllWorkingReports() {
        return maintenanceReportDAOInterface.getAllWorkingReport();
    }




    public List<MaintenanceReport> GetAllFinishedReports() {
        return maintenanceReportDAOInterface.getAllFinishedReport();
    }
}