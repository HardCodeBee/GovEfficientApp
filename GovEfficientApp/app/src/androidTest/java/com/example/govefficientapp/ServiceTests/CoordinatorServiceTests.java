package com.example.govefficientapp.ServiceTests;

import com.example.govefficientapp.Service.CoordinatorService;
import com.example.govefficientapp.Service.SearchService;
import com.example.govefficientapp.Model.AssignmentDAO.*;
import com.example.govefficientapp.Model.MaintenanceReportDAO.*;
import com.example.govefficientapp.Model.UserDAO.*;
import com.example.govefficientapp.Model.SearchEngine.SearchEngine;

import org.junit.Before;
import org.junit.Test;

import java.time.LocalDateTime;
import java.util.*;

import static org.junit.Assert.*;

/**
 * Unit tests for CoordinatorService to verify report approval, rejection,
 * assignment creation, and list retrieval behaviors.
 *
 * @author Shengjie Liu
 */
public class CoordinatorServiceTests {

    /**
     * Stub implementation of MaintenanceReportDAOInterface to track calls
     * and provide dummy reports for testing.
     */
    private static final class StubReportDAO implements MaintenanceReportDAOInterface {
        int lastId = -1;
        ReportStatus lastStatus;
        MaintenanceReport lookup;
        List<MaintenanceReport> submitted = new ArrayList<>();
        List<MaintenanceReport> approved  = new ArrayList<>();
        List<MaintenanceReport> working   = new ArrayList<>();
        List<MaintenanceReport> finished  = new ArrayList<>();

        @Override
        public boolean changeReportState(int id, ReportStatus s) {
            // Record the report ID and status change request
            lastId = id;
            lastStatus = s;
            return true;
        }

        @Override
        public MaintenanceReport getReport(int id) {
            // Return the preset dummy report
            return lookup;
        }

        @Override
        public List<MaintenanceReport> getAllSubmittedReports() {
            return submitted;
        }

        @Override
        public List<MaintenanceReport> getAllApprovedReports() {
            return approved;
        }

        @Override
        public List<MaintenanceReport> getAllWorkingReport() {
            return working;
        }

        @Override
        public List<MaintenanceReport> getAllFinishedReport() {
            return finished;
        }

        // Unused methods stubbed out for interface completeness
        public boolean submitReport(MaintenanceReport r) { return false; }
        public List<MaintenanceReport> getAllOngoingReport() { return List.of(); }
        public List<MaintenanceReport> findReportByCitizen(int id) { return List.of(); }
        public MaintenanceReport createAReport(User u, IssueType i, String d, double la, double lo) { return null; }
        public HashMap<Integer, MaintenanceReport> getMaintenanceReportHistoryMap() { return new HashMap<>(); }
    }

    /**
     * Stub implementation of AssignmentDAOInterface to verify assignment
     * creation and addition behavior.
     */
    private static final class StubAssignDAO implements AssignmentDAOInterface {
        boolean addCalled;
        Assignment lastAdd;
        ArrayList<Integer> lastWorkerList;
        String lastInstr;
        MaintenanceReport lastRpt;
        int lastCoordId;
        Assignment createReturn = new Assignment();

        @Override
        public boolean addNewAssignment(Assignment a) {
            // Mark that addNewAssignment was invoked and record the assignment
            addCalled = true;
            lastAdd = a;
            return true;
        }

        @Override
        public Assignment createAssignment(ArrayList<Integer> w, String i,
                                           MaintenanceReport r, int c) {
            // Record parameters used to create an assignment
            lastWorkerList = w;
            lastInstr = i;
            lastRpt = r;
            lastCoordId = c;
            return createReturn;
        }

        // Unused methods stubbed out for interface completeness
        public boolean allDone(int id) { return false; }
        public void markAssignmentAsDone(int a, int w) {}
        public Assignment getAssignmentByAssignmentID(int id) { return null; }
        public List<Assignment> getOngoingAssignmentsByWorker(int w) { return List.of(); }
        public List<Assignment> getFinishedAssignmentsByWorker(int w) { return List.of(); }
    }

    /**
     * Stub implementation of UserDAOInterface to supply dummy workers list.
     */
    private static final class StubUserDAO implements UserDAOInterface {
        List<User> workers = new ArrayList<>();

        @Override
        public List<User> getAllWorker() {
            return workers;
        }

        // Unused methods stubbed out for interface completeness
        public void addUser(User u) {}
        public User getUser(int id) { return null; }
        public List<User> getAllUsers() { return List.of(); }
        public void updateUser(User u) {}
        public void deleteUser(int id) {}
        public User getUserByEmail(String e) { return null; }
        public List<User> getAllCitizen() { return List.of(); }
        public List<User> getAllCoordinator() { return List.of(); }
        public User gerUserById(int id) { return null; }
    }

    /**
     * Stub subclass of SearchService to verify that the search tree is updated
     * when a report is rejected.
     */
    private static final class StubSearchService extends SearchService {
        boolean updateCalled;

        StubSearchService() {
            super(new SearchEngine(new HashMap<>()));
        }

        @Override
        public void updateTree(MaintenanceReport r) {
            // Record that updateTree was invoked
            updateCalled = true;
        }
    }

    private CoordinatorService cs;
    private StubReportDAO rptDao;
    private StubAssignDAO asnDao;
    private StubUserDAO usrDao;
    private StubSearchService ss;
    private MaintenanceReport dummyRpt;

    /**
     * Set up the CoordinatorService with stub DAOs and a dummy report
     * before each test.
     */
    @Before
    public void setUp() {
        rptDao = new StubReportDAO();
        asnDao = new StubAssignDAO();
        usrDao = new StubUserDAO();
        ss     = new StubSearchService();

        cs = new CoordinatorService(rptDao, asnDao, usrDao, ss);

        // Create a dummy MaintenanceReport with initial SUBMITTED status
        dummyRpt = new MaintenanceReport(
                1, 99, IssueType.ROAD_DAMAGE, "desc",
                LocalDateTime.now(), ReportStatus.SUBMITTED, 0, 0
        );
        rptDao.lookup = dummyRpt;
    }

    /**
     * Verify that assignWorkToWorkers changes the report state to WORKING
     * and adds a new assignment via the DAO.
     */
    @Test
    public void assignWork_updatesReportAndAddsAssignment() {
        Assignment a = new Assignment();
        boolean res = cs.assignWorkToWorkers(1, a);

        assertTrue(res);
        assertTrue(asnDao.addCalled);
        assertEquals(1, rptDao.lastId);
        assertEquals(ReportStatus.WORKING, rptDao.lastStatus);
    }

    /**
     * Verify that approveReport delegates the status change to the report DAO.
     */
    @Test
    public void approveReport_delegatesToDAO() {
        boolean ok = cs.approveReport(2);

        assertTrue(ok);
        assertEquals(2, rptDao.lastId);
        assertEquals(ReportStatus.APPROVED, rptDao.lastStatus);
    }

    /**
     * Verify that rejectReport updates the search index first and then
     * changes the report status to REJECTED in the DAO.
     */
    @Test
    public void rejectReport_updatesTree_thenDAO() {
        boolean ok = cs.rejectReport(3);

        assertTrue(ok);
        assertTrue(ss.updateCalled);
        assertEquals(3, rptDao.lastId);
        assertEquals(ReportStatus.REJECTED, rptDao.lastStatus);
    }

    /**
     * Verify that all report and worker lists are returned correctly
     * from the service, matching the DAO-provided data.
     */
    @Test
    public void getAllLists_delegateCorrectly() {
        MaintenanceReport m = new MaintenanceReport();
        User w = new User();

        // Populate stub DAO lists
        rptDao.submitted = List.of(m);
        rptDao.approved  = List.of(m);
        rptDao.working   = List.of(m);
        rptDao.finished  = List.of(m);
        usrDao.workers   = List.of(w);

        assertSame(m, cs.getAllSubmittedReports().get(0));
        assertSame(m, cs.getAllApprovedReports().get(0));
        assertSame(m, cs.getAllWorkingReports().get(0));
        assertSame(m, cs.GetAllFinishedReports().get(0));
        assertSame(w, cs.getAllWorker().get(0));
    }

    /**
     * Verify that createAssignment builds the assignment correctly
     * using the AssignmentDAO createAssignment method.
     */
    @Test
    public void createAssignment_buildsFromDAOs() {
        ArrayList<Integer> workers = new ArrayList<>(List.of(10, 11));
        Assignment returned = cs.createAssignment(workers, "fix it", 1, 77);

        assertSame(asnDao.createReturn, returned);
        assertEquals(workers, asnDao.lastWorkerList);
        assertEquals("fix it", asnDao.lastInstr);
        assertSame(dummyRpt,  asnDao.lastRpt);
        assertEquals(77, asnDao.lastCoordId);
    }
}
