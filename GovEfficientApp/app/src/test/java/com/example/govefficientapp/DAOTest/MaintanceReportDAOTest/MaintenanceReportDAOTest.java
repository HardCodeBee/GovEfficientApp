package com.example.govefficientapp.DAOTest.MaintanceReportDAOTest;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

import java.time.LocalDateTime;
import java.util.List;

import com.example.govefficientapp.Model.MaintenanceReportDAO.IssueType;
import com.example.govefficientapp.Model.MaintenanceReportDAO.MaintenanceReport;
import com.example.govefficientapp.Model.MaintenanceReportDAO.MaintenanceReportDAO;
import com.example.govefficientapp.Model.MaintenanceReportDAO.MaintenanceReportDAOInterface;
import com.example.govefficientapp.Model.MaintenanceReportDAO.ReportStatus;
import com.example.govefficientapp.Model.UserDAO.User;
import com.example.govefficientapp.Model.UserDAO.UserRole;

public class MaintenanceReportDAOTest {

    private MaintenanceReportDAOInterface dao;
    private User stubUser;

    @Before
    public void setUp() {
        dao = new MaintenanceReportDAO(null);
        // Create a stub User with fixed ID and dummy details
        stubUser = new User(
                5,
                "Stub User",
                "stub@example.com",
                UserRole.CITIZEN,
                "000-000-0000",
                "password"
        );
    }

    @Test
    public void testCreateAReport() {
        MaintenanceReport rpt = dao.createAReport(stubUser, IssueType.WATER_ISSUE, "Leak", 0.1, 0.2);
        assertEquals(0, rpt.getReportId());
        assertEquals(5, rpt.getSubmitterID());
        assertEquals(IssueType.WATER_ISSUE, rpt.getIssueType());
        assertEquals("Leak", rpt.getDescription());
        assertEquals(ReportStatus.SUBMITTED, rpt.getCurrentStatus());
        assertTrue(rpt.getSubmitTime().isBefore(LocalDateTime.now().plusSeconds(1)));
        assertEquals(0.1, rpt.getLatitude(), 0.0);
        assertEquals(0.2, rpt.getLongitude(), 0.0);
    }

    @Test
    public void testSubmitAndStateTransitionsAndQueries() {
        MaintenanceReport rpt = dao.createAReport(stubUser, IssueType.ROAD_DAMAGE, "Pothole", 1.0, 2.0);
        assertTrue(dao.submitReport(rpt));

        List<MaintenanceReport> submitted = dao.getAllSubmittedReports();
        assertEquals(1, submitted.size());
        assertTrue(submitted.contains(rpt));

        List<MaintenanceReport> ongoing = dao.getAllOngoingReport();
        assertEquals(1, ongoing.size());

        List<MaintenanceReport> approved = dao.getAllApprovedReports();
        assertTrue(approved.isEmpty());

        // SUBMITTED → APPROVED
        assertTrue(dao.changeReportState(rpt.getReportId(), ReportStatus.APPROVED));
        assertTrue(dao.getAllApprovedReports().contains(rpt));
        assertFalse(dao.getAllSubmittedReports().contains(rpt));

        // APPROVED → WORKING
        assertTrue(dao.changeReportState(rpt.getReportId(), ReportStatus.WORKING));
        assertTrue(dao.getAllWorkingReport().contains(rpt));
        assertFalse(dao.getAllApprovedReports().contains(rpt));

        // WORKING → DONE
        assertTrue(dao.changeReportState(rpt.getReportId(), ReportStatus.DONE));
        List<MaintenanceReport> finished = dao.getAllFinishedReport();
        assertEquals(1, finished.size());
        MaintenanceReport hist = finished.get(0);
        assertEquals(ReportStatus.DONE, hist.getCurrentStatus());
        assertFalse(dao.getAllOngoingReport().contains(rpt));
    }

    @Test
    public void testInvalidStateTransitions() {
        MaintenanceReport rpt = dao.createAReport(stubUser, IssueType.LIGHTS_ISSUE, "", 0, 0);
        dao.submitReport(rpt);
        assertFalse(dao.changeReportState(rpt.getReportId(), ReportStatus.WORKING));
        assertFalse(dao.changeReportState(rpt.getReportId(), ReportStatus.DONE));

        dao.changeReportState(rpt.getReportId(), ReportStatus.APPROVED);
        assertFalse(dao.changeReportState(rpt.getReportId(), ReportStatus.DONE));
        assertFalse(dao.changeReportState(rpt.getReportId(), ReportStatus.SUBMITTED));
    }

    @Test
    public void testGetReportUnknown() {
        assertNull(dao.getReport(999));
    }
}
