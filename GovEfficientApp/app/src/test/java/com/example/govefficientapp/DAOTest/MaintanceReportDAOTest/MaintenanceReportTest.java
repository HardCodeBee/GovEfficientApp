package com.example.govefficientapp.DAOTest.MaintanceReportDAOTest;

import org.junit.Test;
import static org.junit.Assert.*;

import com.example.govefficientapp.Model.MaintenanceReportDAO.IssueType;
import com.example.govefficientapp.Model.MaintenanceReportDAO.MaintenanceReport;
import com.example.govefficientapp.Model.MaintenanceReportDAO.ReportStatus;

import java.time.LocalDateTime;

public class MaintenanceReportTest {

    @Test
    public void testConstructorAndGetters() {
        int reportId = 7;
        int submitterID = 55;
        IssueType issueType = IssueType.LIGHTS_ISSUE;
        String description = "Streetlight not working";
        LocalDateTime now = LocalDateTime.now();
        ReportStatus status = ReportStatus.SUBMITTED;
        double latitude = 12.34;
        double longitude = 56.78;

        MaintenanceReport report = new MaintenanceReport(
                reportId,
                submitterID,
                issueType,
                description,
                now,
                status,
                latitude,
                longitude
        );

        assertEquals(reportId, report.getReportId());
        assertEquals(submitterID, report.getSubmitterID());
        assertEquals(issueType, report.getIssueType());
        assertEquals(description, report.getDescription());
        assertEquals(now, report.getSubmitTime());
        assertEquals(status, report.getCurrentStatus());
        assertEquals(latitude, report.getLatitude(), 0.0);
        assertEquals(longitude, report.getLongitude(), 0.0);
        assertEquals(0, report.getAssignmentId());
    }

    @Test
    public void testSetters() {
        MaintenanceReport report = new MaintenanceReport();
        report.setReportId(3);
        report.setSubmitterID(99);
        report.setIssueType(IssueType.OTHER);
        report.setDescription("desc");
        LocalDateTime then = LocalDateTime.of(2020,1,1,0,0);
        report.setSubmitTime(then);
        report.setCurrentStatus(ReportStatus.APPROVED);
        report.setLatitude(1.23);
        report.setLongitude(4.56);
        report.setAssignmentId(10);

        assertEquals(3, report.getReportId());
        assertEquals(99, report.getSubmitterID());
        assertEquals(IssueType.OTHER, report.getIssueType());
        assertEquals("desc", report.getDescription());
        assertEquals(then, report.getSubmitTime());
        assertEquals(ReportStatus.APPROVED, report.getCurrentStatus());
        assertEquals(1.23, report.getLatitude(), 0.0);
        assertEquals(4.56, report.getLongitude(), 0.0);
        assertEquals(10, report.getAssignmentId());
    }
}
