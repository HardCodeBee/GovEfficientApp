package com.example.govefficientapp.Model.MaintenanceReportDAO;

import com.example.govefficientapp.Model.UserDAO.User;

import java.util.HashMap;
import java.util.List;

/**
 * Defines the contract for data access operations on maintenance reports.
 * <p>
 * Implementations manage the lifecycle of MaintenanceReport entities,
 * including creation, persistence, state transitions, and various queries
 * for active or historical reports.
 * @author Boliang Liu
 */
public interface MaintenanceReportDAOInterface {

    /**
     * Persists a new maintenance report in the SUBMITTED state.
     * <p>
     * Caller must ensure the report's current status is SUBMITTED before invoking.
     * On success, the report is indexed for subsequent query operations.
     *
     * @param report the MaintenanceReport to store (should have status SUBMITTED)
     * @return true if the report was successfully stored; false otherwise
     */
    boolean submitReport(MaintenanceReport report);

    /**
     * Attempts to transition a report to the specified target status,
     * following defined state flow rules:
     * <ul>
     *   <li>SUBMITTED → APPROVED or REJECTED</li>
     *   <li>APPROVED → WORKING</li>
     *   <li>WORKING → DONE</li>
     * </ul>
     * If moved to DONE or REJECTED, the report is archived in history.
     *
     * @param reportID     unique identifier of the report to update
     * @param targetStatus the desired ReportStatus to transition to
     * @return true if the transition was valid and applied; false if invalid or report not found
     */
    boolean changeReportState(int reportID, ReportStatus targetStatus);

    /**
     * Retrieves a list of all ongoing reports in any active state
     * (SUBMITTED, APPROVED, or WORKING), excluding those archived as DONE or REJECTED.
     *
     * @return List of MaintenanceReport instances currently active
     */
    List<MaintenanceReport> getAllOngoingReport();

    /**
     * Retrieves a list of all reports currently in the WORKING state.
     *
     * @return List of MaintenanceReport instances with status WORKING
     */
    List<MaintenanceReport> getAllWorkingReport();

    /**
     * Retrieves a list of all reports that have completed their lifecycle
     * and moved into historical states (DONE or REJECTED).
     *
     * @return List of archived MaintenanceReport instances in history
     */
    List<MaintenanceReport> getAllFinishedReport();

    /**
     * Fetches a report by its unique identifier, searching active data first,
     * then falling back to the historical archive if not found.
     *
     * @param reportId unique identifier of the desired report
     * @return the corresponding MaintenanceReport, or null if no matching report exists
     */
    MaintenanceReport getReport(int reportId);

    /**
     * Retrieves all reports currently in the SUBMITTED state,
     * pending approval or rejection.
     *
     * @return List of MaintenanceReport instances with status SUBMITTED
     */
    List<MaintenanceReport> getAllSubmittedReports();

    /**
     * Retrieves all reports currently in the APPROVED state,
     * ready to be assigned and worked on.
     *
     * @return List of MaintenanceReport instances with status APPROVED
     */
    List<MaintenanceReport> getAllApprovedReports();

    /**
     * Finds all reports that were submitted by a specific citizen user.
     *
     * @param citizenID user ID of the submitting citizen
     * @return List of MaintenanceReport instances submitted by that user,
     *         or an empty list if none exist
     */
    List<MaintenanceReport> findReportByCitizen(int citizenID);

    /**
     * Creates a new MaintenanceReport object in the SUBMITTED state
     * with the current timestamp, but does not persist it. Caller should
     * invoke submitReport() to store.
     *
     * @param user        the User entity representing the submitting citizen
     * @param issueType   classification of the maintenance issue
     * @param description detailed description of the issue
     * @param latitude    geographic latitude where the issue was observed
     * @param longitude   geographic longitude where the issue was observed
     * @return a fully-initialized MaintenanceReport in SUBMITTED state
     */
    MaintenanceReport createAReport(User user,
                                    IssueType issueType,
                                    String description,
                                    double latitude,
                                    double longitude);

    /**
     * Provides direct access to the internal map of historical reports.
     * Useful for diagnostic or export purposes.
     *
     * @return a HashMap mapping historical report IDs to their MaintenanceReport instances
     */
    HashMap<Integer, MaintenanceReport> getMaintenanceReportHistoryMap();
}