package com.example.govefficientapp.DAOTest.ChatHistoryDAOTest;


import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

import com.example.govefficientapp.Model.ChatHistoryDAO.ChatHistoryDAO;
import com.example.govefficientapp.Model.ChatHistoryDAO.ChatHistoryDAOInterface;

import java.util.List;
import java.util.ArrayList;

public class ChatHistoryDAOTest {

    private ChatHistoryDAOInterface dao;

    @Before
    public void setUp() {
        dao = new ChatHistoryDAO();
    }

    @Test
    public void testSaveAndLoadSession() {
        int sessionId = 1;
        String prompt = "What's the time?";
        String answer = "It's noon.";

        // Initially empty
        List<String> empty = dao.loadSession(sessionId);
        assertTrue("New session should have no entries", empty.isEmpty());

        // Save one entry
        dao.save(sessionId, prompt, answer);
        List<String> history = dao.loadSession(sessionId);
        assertEquals("Session should contain one entry after save", 1, history.size());
        assertEquals(prompt + "\n" + answer, history.get(0));
    }

    @Test
    public void testGetAllSessionId() {
        // No sessions initially
        List<Integer> ids = dao.getAllSessionId();
        assertTrue("No sessions should exist yet", ids.isEmpty());

        // Save two sessions
        dao.save(10, "p1", "a1");
        dao.save(20, "p2", "a2");

        List<Integer> after = dao.getAllSessionId();
        assertTrue("Should contain session 10", after.contains(10));
        assertTrue("Should contain session 20", after.contains(20));
        assertEquals("Should have exactly two sessions", 2, after.size());
    }

    @Test
    public void testGetChatHistoryBySessionIdReturnsModifiableList() {
        int session = 5;
        dao.save(session, "prompt", "answer");
        ArrayList<String> list = dao.getChatHistoryBySessionId(session);

        // Should be a new list instance
        list.add("new entry");
        assertEquals("Original DAO data should not include modifications to returned list", 1, dao.loadSession(session).size());
    }

    @Test
    public void testSaveWithoutIdGeneratesSequentialIds() {
        String p1 = "first?";
        String a1 = "first!";
        int id1 = dao.saveWithoutId(p1, a1);
        assertEquals("First generated ID should be 1", 1, id1);
        assertEquals(1, dao.loadSession(id1).size());

        String p2 = "second?";
        String a2 = "second!";
        int id2 = dao.saveWithoutId(p2, a2);
        assertEquals("Second generated ID should be 2", 2, id2);
        assertEquals(1, dao.loadSession(id2).size());
    }

    @Test
    public void testLoadUnknownSessionReturnsEmptyList() {
        List<String> unknown = dao.loadSession(999);
        assertNotNull("loadSession should not return null", unknown);
        assertTrue("Unknown session should yield empty list", unknown.isEmpty());
    }
}
