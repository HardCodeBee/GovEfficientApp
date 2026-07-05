package com.example.govefficientapp.DAOTest.UserDAOTest;


import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

import com.example.govefficientapp.Model.UserDAO.User;
import com.example.govefficientapp.Model.UserDAO.UserDAO;
import com.example.govefficientapp.Model.UserDAO.UserRole;

import java.util.HashMap;
import java.util.List;

public class UserDAOTest {

    private UserDAO dao;

    @Before
    public void setUp() {
        // Pass null context to start with empty map
        dao = new UserDAO(null);
    }

    @Test
    public void testLoadUsersFromJSONWithNullContext() {
        HashMap<Integer, User> map = dao.loadUsersFromJSON(null);
        assertNotNull(map);
        assertTrue(map.isEmpty());
        assertTrue(dao.getAllUsers().isEmpty());
    }

    @Test
    public void testAddGetDeleteUser() {
        User user = new User(1, "Carol", "carol@example.com", UserRole.CITIZEN, "111", "pwd");
        dao.addUser(user);
        assertEquals(user, dao.getUser(1));

        dao.deleteUser(1);
        assertNull(dao.getUser(1));
    }

    @Test
    public void testGetAllUsersAndUpdateUser() {
        User u1 = new User(2, "Dave", "dave@example.com", UserRole.WORKER, "222", "pw1");
        User u2 = new User(3, "Eve", "eve@example.com", UserRole.COORDINATOR, "333", "pw2");
        dao.addUser(u1);
        dao.addUser(u2);

        List<User> all = dao.getAllUsers();
        assertEquals(2, all.size());
        assertTrue(all.contains(u1) && all.contains(u2));

        u1.setName("David");
        dao.updateUser(u1);
        assertEquals("David", dao.getUser(2).getName());
    }

    @Test
    public void testGetUserByEmail() {
        User u = new User(4, "Frank", "frank@example.com", UserRole.WORKER, "444", "pw");
        dao.addUser(u);
        assertEquals(u, dao.getUserByEmail("frank@example.com"));
        assertNull(dao.getUserByEmail("noone@example.com"));
    }

    @Test
    public void testGetAllByRole() {
        User c1 = new User(5, "Gina", "gina@example.com", UserRole.CITIZEN, "555", "pw");
        User w1 = new User(6, "Hank", "hank@example.com", UserRole.WORKER, "666", "pw");
        User co1 = new User(7, "Ivy", "ivy@example.com", UserRole.COORDINATOR, "777", "pw");
        dao.addUser(c1);
        dao.addUser(w1);
        dao.addUser(co1);

        List<User> citizens = dao.getAllCitizen();
        assertTrue(citizens.contains(c1) && !citizens.contains(w1));

        List<User> workers = dao.getAllWorker();
        assertTrue(workers.contains(w1) && !workers.contains(co1));

        List<User> coords = dao.getAllCoordinator();
        assertTrue(coords.contains(co1) && !coords.contains(c1));
    }

    @Test
    public void testGerUserByIdAlias() {
        User u = new User(8, "Jack", "jack@example.com", UserRole.CITIZEN, "888", "pw");
        dao.addUser(u);
        assertEquals(u, dao.gerUserById(8));
    }
}
