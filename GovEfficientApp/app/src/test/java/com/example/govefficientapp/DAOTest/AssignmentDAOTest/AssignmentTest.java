package com.example.govefficientapp.DAOTest.AssignmentDAOTest;


import org.junit.Test;
import static org.junit.Assert.*;

import com.example.govefficientapp.Model.AssignmentDAO.Assignment;
import com.example.govefficientapp.Model.AssignmentDAO.AssignmentStatus;
import com.example.govefficientapp.Model.MaintenanceReportDAO.MaintenanceReport;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;

public class AssignmentTest {

    @Test
    public void testConstructorAndGetters() {
        int assignmentId = 5;
        MaintenanceReport report = null; // stub
        int coordinatorId = 42;
        ArrayList<Integer> workers = new ArrayList<>(Arrays.asList(1, 2));
        ArrayList<AssignmentStatus> statuses = new ArrayList<>(Arrays.asList(AssignmentStatus.IN_PROGRESS, AssignmentStatus.DONE));
        LocalDateTime now = LocalDateTime.now();
        String instruction = "Test instruction";

        Assignment assignment = new Assignment(assignmentId, report, coordinatorId, workers, statuses, now, instruction);

        assertEquals(assignmentId, assignment.getAssignmentId());
        assertEquals(report, assignment.getReport());
        assertEquals(coordinatorId, assignment.getCoordinatorId());
        assertEquals(workers, assignment.getWorkerIdList());
        assertEquals(statuses, assignment.getAssignmentStatus());
        assertEquals(now, assignment.getAssignedAt());
        assertEquals(instruction, assignment.getInstruction());
    }

    @Test
    public void testUpdateStatusAndAddStatus() {
        ArrayList<Integer> workers = new ArrayList<>(Arrays.asList(1));
        ArrayList<AssignmentStatus> statuses = new ArrayList<>(Arrays.asList(AssignmentStatus.IN_PROGRESS));
        Assignment assignment = new Assignment(0, null, 0, workers, statuses, LocalDateTime.now(), "");

        assignment.updateStatus(0, AssignmentStatus.DONE);
        assertEquals(AssignmentStatus.DONE, assignment.getAssignmentStatus().get(0));

        assignment.addStatus(AssignmentStatus.IN_PROGRESS);
        assertEquals(AssignmentStatus.IN_PROGRESS, assignment.getAssignmentStatus().get(1));
    }

    @Test
    public void testSetAssignmentStatusByWorkerId() {
        ArrayList<Integer> workers = new ArrayList<>(Arrays.asList(1, 2));
        ArrayList<AssignmentStatus> statuses = new ArrayList<>(Arrays.asList(AssignmentStatus.IN_PROGRESS, AssignmentStatus.IN_PROGRESS));
        Assignment assignment = new Assignment(0, null, 0, workers, statuses, LocalDateTime.now(), "");

        assignment.setAssignmentStatus(2, AssignmentStatus.DONE);
        assertEquals(AssignmentStatus.DONE, assignment.getAssignmentStatusByWorkerId(2));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testSetAssignmentStatusInvalidWorker() {
        Assignment assignment = new Assignment(0, null, 0, new ArrayList<>(Arrays.asList(1)), new ArrayList<>(Arrays.asList(AssignmentStatus.IN_PROGRESS)), LocalDateTime.now(), "");
        assignment.setAssignmentStatus(99, AssignmentStatus.DONE);
    }

    @Test
    public void testIsDone() {
        ArrayList<Integer> workers = new ArrayList<>(Arrays.asList(1, 2));
        ArrayList<AssignmentStatus> statuses = new ArrayList<>(Arrays.asList(AssignmentStatus.DONE, AssignmentStatus.DONE));
        Assignment assignment = new Assignment(0, null, 0, workers, statuses, LocalDateTime.now(), "");
        assertTrue(assignment.isDone());

        statuses.set(1, AssignmentStatus.IN_PROGRESS);
        assignment = new Assignment(0, null, 0, workers, statuses, LocalDateTime.now(), "");
        assertFalse(assignment.isDone());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testGetAssignmentStatusByWorkerIdInvalid() {
        Assignment assignment = new Assignment(0, null, 0, new ArrayList<>(Arrays.asList(1)), new ArrayList<>(Arrays.asList(AssignmentStatus.IN_PROGRESS)), LocalDateTime.now(), "");
        assignment.getAssignmentStatusByWorkerId(99);
    }
}
