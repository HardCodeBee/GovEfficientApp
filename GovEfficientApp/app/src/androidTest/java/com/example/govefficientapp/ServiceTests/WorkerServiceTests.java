package com.example.govefficientapp.ServiceTests;

import com.example.govefficientapp.Service.WorkerService;
import com.example.govefficientapp.Service.SearchService;
import com.example.govefficientapp.Model.AssignmentDAO.*;
import com.example.govefficientapp.Model.MaintenanceReportDAO.*;
import com.example.govefficientapp.Model.UserDAO.User;
import com.example.govefficientapp.Model.SearchEngine.SearchEngine;

import org.junit.Before;
import org.junit.Test;

import java.util.*;

import static org.junit.Assert.*;

/**
 * Unit tests for WorkerService to verify assignment completion behavior,
 * report status updates, and delegation of assignment list retrieval.
 *
 * @author Shengjie Liu
 */
public class WorkerServiceTests {

    /**
     * Stub implementation of MaintenanceReportDAOInterface to capture
     * report status change requests.
     */
    private static final class StubMaintenanceDAO implements MaintenanceReportDAOInterface {
        int lastChangedId = -1;
        ReportStatus lastStatus = null;

        @Override
        public boolean changeReportState(int reportID, ReportStatus status) {
            // Record the report ID and the requested status change
            lastChangedId = reportID;
            lastStatus    = status;
            return true;
        }

        @Override
        public MaintenanceReport getReport(int id) {
            // Not used in these tests
            return null;
        }

        // Unused methods stubbed out for interface completeness
        public boolean submitReport(MaintenanceReport r) { return false; }
        public List<MaintenanceReport> getAllOngoingReport() { return List.of(); }
        public List<MaintenanceReport> getAllWorkingReport() { return List.of(); }
        public List<MaintenanceReport> getAllFinishedReport() { return List.of(); }
        public List<MaintenanceReport> getAllSubmittedReports() { return List.of(); }
        public List<MaintenanceReport> getAllApprovedReports() { return List.of(); }
        public List<MaintenanceReport> findReportByCitizen(int id) { return List.of(); }
        public MaintenanceReport createAReport(User user, IssueType t, String d,
                                               double la, double lo) { return null; }
        public HashMap<Integer, MaintenanceReport> getMaintenanceReportHistoryMap() {
            return new HashMap<>();
        }
    }

    /**
     * Stub implementation of AssignmentDAOInterface to capture
     * assignment completion and list retrieval behaviors.
     */
    private static final class StubAssignmentDAO implements AssignmentDAOInterface {
        boolean markCalled = false;
        int     markAssignId;
        int     markWorkerId;
        boolean allDoneFlag = false;

        List<Assignment> ongoing  = new ArrayList<>();
        List<Assignment> finished = new ArrayList<>();

        @Override
        public void markAssignmentAsDone(int assignmentID, int workerID) {
            // Record that completion was marked and save parameters
            markCalled     = true;
            markAssignId   = assignmentID;
            markWorkerId   = workerID;
        }

        @Override
        public boolean allDone(int reportID) {
            // Return preset flag indicating if all assignments are done
            return allDoneFlag;
        }

        @Override
        public List<Assignment> getOngoingAssignmentsByWorker(int w) {
            // Return preset ongoing assignment list
            return ongoing;
        }

        @Override
        public List<Assignment> getFinishedAssignmentsByWorker(int w) {
            // Return preset finished assignment list
            return finished;
        }

        // Unused methods stubbed out for interface completeness
        public boolean addNewAssignment(Assignment a) { return false; }
        public Assignment getAssignmentByAssignmentID(int id) { return null; }
        public Assignment createAssignment(ArrayList<Integer> w, String i,
                                           MaintenanceReport r, int c) { return null; }
    }

    /**
     * Stub subclass of SearchService to verify that the search index is
     * updated when all assignments for a report are completed.
     */
    private static final class StubSearchService extends SearchService {
        boolean updateCalled = false;

        StubSearchService() {
            super(new SearchEngine(new HashMap<>()));
        }

        @Override
        public void updateTree(MaintenanceReport r) {
            // Record that updateTree was invoked
            updateCalled = true;
        }
    }

    private WorkerService    workerService;
    private StubMaintenanceDAO mDao;
    private StubAssignmentDAO  aDao;
    private StubSearchService  sService;

    /**
     * Initialize WorkerService with stub DAOs and search service before each test.
     */
    @Before
    public void setUp() {
        mDao         = new StubMaintenanceDAO();
        aDao         = new StubAssignmentDAO();
        sService     = new StubSearchService();
        workerService = new WorkerService(mDao, aDao, sService);
    }

    /**
     * Test that marking an assignment as done triggers the DAO mark call,
     * updates the search index, and changes the report status to DONE
     * when all assignments are completed.
     */
    @Test
    public void markAssignment_updatesReport_whenAllDone() {
        aDao.allDoneFlag = true;

        boolean ok = workerService.markAssignmentAsDone(
                /*assignmentId*/ 123,
                /*reportId*/     7,
                /*workerId*/     42
        );

        assertTrue(ok);
        assertTrue(aDao.markCalled);
        assertEquals(123, aDao.markAssignId);
        assertEquals(42,  aDao.markWorkerId);

        assertTrue(sService.updateCalled);
        assertEquals(7, mDao.lastChangedId);
        assertEquals(ReportStatus.DONE, mDao.lastStatus);
    }

    /**
     * Test that marking an assignment as done does not update the report
     * status or search index if not all assignments are completed.
     */
    @Test
    public void markAssignment_noReportUpdate_whenNotAllDone() {
        aDao.allDoneFlag = false;

        workerService.markAssignmentAsDone(
                /*assignmentId*/ 222,
                /*reportId*/     5,
                /*workerId*/     11
        );

        assertTrue(aDao.markCalled);
        assertFalse(sService.updateCalled);
        assertEquals(-1, mDao.lastChangedId);
    }

    /**
     * Test that getOngoingAssignmentsByWorker delegates the call to the DAO
     * and returns the DAO's list.
     */
    @Test
    public void getOngoingAssignments_delegatesToDAO() {
        Assignment stub = new Assignment();
        aDao.ongoing = List.of(stub);

        List<Assignment> list = workerService.getOngoingAssignmentsByWorker(1);
        assertSame(stub, list.get(0));
    }

    /**
     * Test that getFinishedAssignments delegates the call to the DAO
     * and returns the DAO's list.
     */
    @Test
    public void getFinishedAssignments_delegatesToDAO() {
        Assignment stub = new Assignment();
        aDao.finished = List.of(stub);

        List<Assignment> list = workerService.getFinishedAssignments(1);
        assertSame(stub, list.get(0));
    }
}
