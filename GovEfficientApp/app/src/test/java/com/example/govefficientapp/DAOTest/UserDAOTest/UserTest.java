package com.example.govefficientapp.DAOTest.UserDAOTest;


import org.junit.Test;
import static org.junit.Assert.*;

import com.example.govefficientapp.Model.UserDAO.User;
import com.example.govefficientapp.Model.UserDAO.UserRole;

public class UserTest {

    @Test
    public void testConstructorAndGetters() {
        int id = 10;
        String name = "Alice";
        String email = "alice@example.com";
        UserRole role = UserRole.WORKER;
        String phone = "123-456-7890";
        String password = "secret";

        User user = new User(id, name, email, role, phone, password);

        assertEquals(id, user.getUserId());
        assertEquals(name, user.getName());
        assertEquals(email, user.getEmail());
        assertEquals(role, user.getRole());
        assertEquals(phone, user.getPhoneNumber());
        assertEquals(password, user.getPassword());
        assertEquals(name, user.getLabel());
    }

    @Test
    public void testSetters() {
        User user = new User(0, "", "", UserRole.CITIZEN, "", "");
        user.setUserId(20);
        user.setName("Bob");
        user.setEmail("bob@example.com");
        user.setRole(UserRole.COORDINATOR);
        user.setPhoneNumber("098-765-4321");
        user.setPassword("newpass");

        assertEquals(20, user.getUserId());
        assertEquals("Bob", user.getName());
        assertEquals("bob@example.com", user.getEmail());
        assertEquals(UserRole.COORDINATOR, user.getRole());
        assertEquals("098-765-4321", user.getPhoneNumber());
        assertEquals("newpass", user.getPassword());
        assertTrue(user.toString().contains("userId=20"));
        assertTrue(user.toString().contains("name='Bob'"));
        assertFalse(user.toString().contains("password"));
    }
}
