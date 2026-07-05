package com.example.govefficientapp.DAOTest.UserDAOTest;

import org.junit.Test;
import static org.junit.Assert.*;

import com.example.govefficientapp.Model.UserDAO.UserRole;

public class UserRoleTest {

    @Test
    public void testValues() {
        assertArrayEquals(
                "Enum should contain CITIZEN, WORKER, COORDINATOR",
                new UserRole[]{UserRole.CITIZEN, UserRole.WORKER, UserRole.COORDINATOR},
                UserRole.values()
        );
    }

    @Test
    public void testValueOf() {
        assertEquals(UserRole.CITIZEN, UserRole.valueOf("CITIZEN"));
        assertEquals(UserRole.WORKER, UserRole.valueOf("WORKER"));
        assertEquals(UserRole.COORDINATOR, UserRole.valueOf("COORDINATOR"));
    }
}
