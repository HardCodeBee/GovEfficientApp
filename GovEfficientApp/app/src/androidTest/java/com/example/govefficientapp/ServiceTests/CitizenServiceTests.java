
package com.example.govefficientapp.ServiceTests;

import com.example.govefficientapp.Service.CitizenService;
import com.example.govefficientapp.Model.MaintenanceReportDAO.*;
import com.example.govefficientapp.Model.UserDAO.User;

import org.junit.Before;
import org.junit.Test;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.Assert.*;

/**
 * JUnit 4 tests for CitizenService.
 * Checks delegation to the DAO for submitting and querying maintenance reports.
 *
 * @author Shengjie Liu
 */
public class CitizenServiceTests {

    /**
     * Stub implementation of MaintenanceReportDAOInterface
     * to observe DAO interactions.
     */
    private static final class StubMaintenanceDAO implements MaintenanceReportDAOInterface {
        boolean submitCalled = false;
        MaintenanceReport submitArg;
        int lastCitizenQueried = -1;
        List<MaintenanceReport> reportsForCitizen = List.of();
        MaintenanceReport createReportResult;

        @Override
        public boolean submitReport(MaintenanceReport report) {
            submitCalled = true;
            submitArg = report;
            return true;
        }

        @Override
        public List<MaintenanceReport> findReportByCitizen(int citizenID) {
            lastCitizenQueried = citizenID;
            return reportsForCitizen;
        }

        @Override
        public MaintenanceReport createAReport(User user,
                                               IssueType issueType,
                                               String description,
                                               double latitude,
                                               double longitude) {
            return createReportResult;
        }

        // Unused methods omitted for brevity
        public boolean changeReportState(int id, ReportStatus to) { return false; }
        public MaintenanceReport getReport(int id) { return null; }
        public List<MaintenanceReport> getAllWorkingReport() { return List.of(); }
        public List<MaintenanceReport> getAllOngoingReport() { return List.of(); }
        public List<MaintenanceReport> getAllFinishedReport() { return List.of(); }
        public List<MaintenanceReport> getAllSubmittedReports() { return List.of(); }
        public List<MaintenanceReport> getAllApprovedReports() { return List.of(); }
        public java.util.HashMap<Integer, MaintenanceReport> getMaintenanceReportHistoryMap() {
            return new java.util.HashMap<>();
        }
    }

    private CitizenService citizenService;
    private StubMaintenanceDAO dao;

    /**
     * Set up a CitizenService with a stub DAO before each test.
     */
    @Before
    public void setUp() {
        dao = new StubMaintenanceDAO();
        citizenService = new CitizenService(dao);
    }

    /**
     * Verifies submitReport() delegates to the DAO and passes the correct report.
     */
    @Test
    public void submitReport_delegatesToDAO() {
        MaintenanceReport dummy = new MaintenanceReport();
        boolean ok = citizenService.submitReport(dummy);

        assertTrue(ok);
        assertTrue(dao.submitCalled);
        assertSame(dummy, dao.submitArg);
    }

    /**
     * Ensures getAllSubmittedReports() returns the list provided by the DAO
     * and queries the correct citizen ID.
     */
    @Test
    public void getAllSubmittedReports_returnsListFromDAO() {
        int userId = 42;
        MaintenanceReport r1 = new MaintenanceReport(
                1, userId, IssueType.ROAD_DAMAGE,
                "desc", LocalDateTime.now(),
                ReportStatus.SUBMITTED, 0, 0);
        dao.reportsForCitizen = List.of(r1);

        List<MaintenanceReport> list = citizenService.getAllSubmittedReports(userId);

        assertEquals(1, list.size());
        assertSame(r1, list.get(0));
        assertEquals(userId, dao.lastCitizenQueried);
    }

    /**
     * Checks createAReport() passes parameters through and returns the DAO's result.
     */
    @Test
    public void createAReport_passesThroughToDAO() {
        User alice = new User();
        MaintenanceReport expected = new MaintenanceReport();
        dao.createReportResult = expected;

        MaintenanceReport actual = citizenService.createAReport(
                alice, IssueType.WATER_ISSUE,
                "burst pipe", -35.3, 149.1);

        assertSame(expected, actual);
    }
}
