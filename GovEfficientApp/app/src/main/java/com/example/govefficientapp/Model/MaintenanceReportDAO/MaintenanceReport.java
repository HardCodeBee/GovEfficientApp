package com.example.govefficientapp.Model.MaintenanceReportDAO;

import java.time.LocalDateTime;

/**
 * Represents a maintenance report submitted by a citizen.
 * <p>
 * Encapsulates the report's metadata, location, description, and status.
 * @author Boliang Liu
 */
public class MaintenanceReport {
    /**
     * Unique identifier for this report.
     */
    private int reportId;

    /**
     * User ID of the citizen who submitted the report.
     */
    private int submitterID;

    /**
     * Category or type of the issue (e.g., POTHOLE, BROKEN_LIGHT).
     */
    private IssueType issueType;

    /**
     * Detailed description of the maintenance issue provided by the citizen.
     */
    private String description;

    /**
     * Timestamp when the report was submitted.
     */
    private LocalDateTime submitTime;

    /**
     * Current status in the report lifecycle (e.g., PENDING, APPROVED, RESOLVED).
     */
    private ReportStatus currentStatus;

    /**
     * GPS latitude coordinate of the issue's location.
     */
    private double latitude;

    /**
     * GPS longitude coordinate of the issue's location.
     */
    private double longitude;

    /**
     * Identifier of the assignment associated with this report, if any.
     */
    private int assignmentId;

    /**
     * Constructs a fully initialized MaintenanceReport.
     *
     * @param reportId       unique report identifier
     * @param submitterID    ID of the citizen who submitted the report
     * @param issueType      category/type of the reported issue
     * @param description    detailed description of the issue
     * @param submitTime     timestamp when the report was created
     * @param currentStatus  current lifecycle status of the report
     * @param latitude       GPS latitude of the issue location
     * @param longitude      GPS longitude of the issue location
     */
    public MaintenanceReport(int reportId,
                             int submitterID,
                             IssueType issueType,
                             String description,
                             LocalDateTime submitTime,
                             ReportStatus currentStatus,
                             double latitude,
                             double longitude) {
        this.reportId = reportId;
        this.submitterID = submitterID;
        this.issueType = issueType;
        this.description = description;
        this.submitTime = submitTime;
        this.currentStatus = currentStatus;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    /**
     * Default constructor for frameworks or deserialization.
     */
    public MaintenanceReport() {
        // No initialization; setters can be used to populate fields
    }

    // ----------------------------------------
    // Getters and Setters
    // ----------------------------------------

    /**
     * @return unique identifier of this report
     */
    public int getReportId() {
        return reportId;
    }

    /**
     * @param reportId set the unique identifier for this report
     */
    public void setReportId(int reportId) {
        this.reportId = reportId;
    }

    /**
     * @return user ID of the citizen who submitted the report
     */
    public int getSubmitterID() {
        return submitterID;
    }

    /**
     * @param submitterID set the ID of the report submitter
     */
    public void setSubmitterID(int submitterID) {
        this.submitterID = submitterID;
    }

    /**
     * @return the issue type/category of this report
     */
    public IssueType getIssueType() {
        return issueType;
    }

    /**
     * @param issueType set the issue type/category for this report
     */
    public void setIssueType(IssueType issueType) {
        this.issueType = issueType;
    }

    /**
     * @return detailed description of the maintenance issue
     */
    public String getDescription() {
        return description;
    }

    /**
     * @param description set the detailed description of the issue
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * @return timestamp when the report was submitted
     */
    public LocalDateTime getSubmitTime() {
        return submitTime;
    }

    /**
     * @param submitTime set the submission timestamp for this report
     */
    public void setSubmitTime(LocalDateTime submitTime) {
        this.submitTime = submitTime;
    }

    /**
     * @return the current status of the report in its lifecycle
     */
    public ReportStatus getCurrentStatus() {
        return currentStatus;
    }

    /**
     * @param currentStatus set the lifecycle status of this report
     */
    public void setCurrentStatus(ReportStatus currentStatus) {
        this.currentStatus = currentStatus;
    }

    /**
     * @return GPS latitude of the reported issue
     */
    public double getLatitude() {
        return latitude;
    }

    /**
     * @param latitude set the GPS latitude for this report
     */
    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    /**
     * @return GPS longitude of the reported issue
     */
    public double getLongitude() {
        return longitude;
    }

    /**
     * @param longitude set the GPS longitude for this report
     */
    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }

    /**
     * @return the ID of the assignment associated with this report
     */
    public int getAssignmentId() {
        return assignmentId;
    }

    /**
     * @param assignmentId set the associated assignment ID for this report
     */
    public void setAssignmentId(int assignmentId) {
        this.assignmentId = assignmentId;
    }
}