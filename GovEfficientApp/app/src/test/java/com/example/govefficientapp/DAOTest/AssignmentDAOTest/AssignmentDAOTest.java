package com.example.govefficientapp.DAOTest.AssignmentDAOTest;


import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

import com.example.govefficientapp.Model.AssignmentDAO.Assignment;
import com.example.govefficientapp.Model.AssignmentDAO.AssignmentDAO;
import com.example.govefficientapp.Model.AssignmentDAO.AssignmentDAOInterface;
import com.example.govefficientapp.Model.AssignmentDAO.AssignmentStatus;

import java.util.ArrayList;
import java.util.List;

public class AssignmentDAOTest {

    private AssignmentDAOInterface dao;

    @Before
    public void setUp() {
        dao = new AssignmentDAO(null);
    }

    @Test
    public void testCreateAssignment() {
        ArrayList<Integer> workers = new ArrayList<>();
        workers.add(1);
        workers.add(2);
        String instruction = "Inspect site";
        int coordinatorId = 99;

        Assignment assignment = dao.createAssignment(workers, instruction, null, coordinatorId);

        assertEquals(0, assignment.getAssignmentId());
        assertEquals(workers, assignment.getWorkerIdList());
        assertEquals(coordinatorId, assignment.getCoordinatorId());
        assertEquals(instruction, assignment.getInstruction());
        assertNotNull(assignment.getAssignedAt());
        for (AssignmentStatus status : assignment.getAssignmentStatus()) {
            assertEquals(AssignmentStatus.IN_PROGRESS, status);
        }
    }

    @Test
    public void testAddNewAndGetById() {
        Assignment assignment = dao.createAssignment(new ArrayList<Integer>() {{ add(1); }}, "Inst", null, 1);
        dao.addNewAssignment(assignment);

        Assignment fromDao = dao.getAssignmentByAssignmentID(assignment.getAssignmentId());
        assertNotNull(fromDao);
        assertEquals(assignment, fromDao);
    }

    @Test
    public void testOngoingAndFinishedAndMarkAndAllDone() {
        ArrayList<Integer> workers = new ArrayList<>();
        workers.add(1);
        workers.add(2);
        Assignment assignment = dao.createAssignment(workers, "Work", null, 1);
        dao.addNewAssignment(assignment);

        List<Assignment> ongoing1 = dao.getOngoingAssignmentsByWorker(1);
        assertEquals(1, ongoing1.size());
        List<Assignment> finished1 = dao.getFinishedAssignmentsByWorker(1);
        assertTrue(finished1.isEmpty());
        assertFalse(dao.allDone(assignment.getAssignmentId()));

        dao.markAssignmentAsDone(assignment.getAssignmentId(), 1);
        ongoing1 = dao.getOngoingAssignmentsByWorker(1);
        assertTrue(ongoing1.isEmpty());
        finished1 = dao.getFinishedAssignmentsByWorker(1);
        assertEquals(1, finished1.size());
        assertFalse(dao.allDone(assignment.getAssignmentId()));

        dao.markAssignmentAsDone(assignment.getAssignmentId(), 2);
        assertTrue(dao.allDone(assignment.getAssignmentId()));
    }

    @Test
    public void testAllDoneUnknownAssignment() {
        assertFalse(dao.allDone(999));
    }
}
