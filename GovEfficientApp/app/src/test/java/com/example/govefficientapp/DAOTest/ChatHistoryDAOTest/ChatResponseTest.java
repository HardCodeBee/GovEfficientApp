package com.example.govefficientapp.DAOTest.ChatHistoryDAOTest;

import org.junit.Test;
import static org.junit.Assert.*;

import com.example.govefficientapp.Model.ChatHistoryDAO.ChatResponse;

public class ChatResponseTest {

    @Test
    public void testConstructorAndGetters() {
        String answer = "Hello, world!";
        int sessionId = 123;

        ChatResponse response = new ChatResponse(answer, sessionId);

        assertEquals("Answer should match the constructor argument", answer, response.getAnswer());
        assertEquals("Session ID should match the constructor argument", sessionId, response.getSessionId());
    }
}