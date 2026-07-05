package com.example.govefficientapp.Service;

import com.example.govefficientapp.Model.MaintenanceReportDAO.IssueType;
import com.example.govefficientapp.Model.MaintenanceReportDAO.MaintenanceReport;
import com.example.govefficientapp.Model.MaintenanceReportDAO.MaintenanceReportDAOInterface;
import com.example.govefficientapp.Model.UserDAO.User;

import java.util.List;

/**
 * Service layer handling operations available to citizen users for creating,
 * submitting, and retrieving maintenance reports.
 * <p>
 * Delegates persistence to a {@link MaintenanceReportDAOInterface}.
 * @author Boliang Liu
 */
public class CitizenService {
    /**
     * DAO interface for persistence operations on MaintenanceReport entities.
     */
    private final MaintenanceReportDAOInterface maintenanceReportDAOInterface;

    /**
     * Constructs a CitizenService with the specified MaintenanceReport DAO.
     *
     * @param maintenanceReportDAOInterface DAO for report creation and retrieval
     */
    public CitizenService(MaintenanceReportDAOInterface maintenanceReportDAOInterface) {
        this.maintenanceReportDAOInterface = maintenanceReportDAOInterface;
    }

    /**
     * Persists a new maintenance report in the data store.
     *
     * @param report the {@link MaintenanceReport} object to save
     * @return {@code true} if the report was successfully saved; {@code false} otherwise
     */
    public boolean submitReport(MaintenanceReport report) {
        return maintenanceReportDAOInterface.submitReport(report);
    }

    /**
     * Retrieves all reports submitted by a specific citizen.
     *
     * @param citizenID unique identifier of the citizen
     * @return a {@link List} of {@link MaintenanceReport} objects submitted by the citizen;
     *         empty list if none found
     */
    public List<MaintenanceReport> getAllSubmittedReports(int citizenID) {
        return maintenanceReportDAOInterface.findReportByCitizen(citizenID);
    }

    /**
     * Creates a new MaintenanceReport instance with the provided details.
     * Note: this method does not persist the report; use {@link #submitReport(MaintenanceReport)}
     * to save it.
     *
     * @param user        the {@link User} submitting the report
     * @param issueType   type/category of the maintenance issue
     * @param description detailed description of the issue
     * @param latitude    GPS latitude of the issue location
     * @param longitude   GPS longitude of the issue location
     * @return a new {@link MaintenanceReport} object ready for submission
     */
    public MaintenanceReport createAReport(User user,
                                           IssueType issueType,
                                           String description,
                                           double latitude,
                                           double longitude) {
        return maintenanceReportDAOInterface.createAReport(
                user, issueType, description, latitude, longitude);
    }
}