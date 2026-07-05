package com.example.govefficientapp.Model.MaintenanceReportDAO;

/**
 * Enum representing the various lifecycle states of a maintenance report.
 * <p>
 * Defines the permitted stages from initial submission through resolution.
 * @author Boliang Liu
 */
public enum ReportStatus {
    /**
     * The report has been submitted by a citizen and is awaiting review.
     */
    SUBMITTED,

    /**
     * The report has been reviewed and approved by a coordinator for further action.
     */
    APPROVED,

    /**
     * The report has been reviewed and rejected by a coordinator.
     */
    REJECTED,

    /**
     * A field worker is actively working on resolving the reported issue.
     */
    WORKING,

    /**
     * The reported issue has been resolved and the report is marked complete.
     */
    DONE
}
