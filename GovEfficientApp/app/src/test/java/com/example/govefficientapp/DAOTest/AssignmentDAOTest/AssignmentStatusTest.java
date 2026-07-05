package com.example.govefficientapp.DAOTest.AssignmentDAOTest;

import org.junit.Test;
import static org.junit.Assert.*;

import com.example.govefficientapp.Model.AssignmentDAO.AssignmentStatus;

public class AssignmentStatusTest {

    @Test
    public void testValues() {
        assertArrayEquals("Enum should have IN_PROGRESS then DONE",
                new AssignmentStatus[]{AssignmentStatus.IN_PROGRESS, AssignmentStatus.DONE},
                AssignmentStatus.values()
        );
    }

    @Test
    public void testValueOf() {
        assertEquals(AssignmentStatus.IN_PROGRESS, AssignmentStatus.valueOf("IN_PROGRESS"));
        assertEquals(AssignmentStatus.DONE, AssignmentStatus.valueOf("DONE"));
    }
}