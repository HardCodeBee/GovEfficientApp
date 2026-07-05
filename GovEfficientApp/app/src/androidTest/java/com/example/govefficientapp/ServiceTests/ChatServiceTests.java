
package com.example.govefficientapp.ServiceTests;

import com.example.govefficientapp.Service.ChatService;
import org.junit.Before;
import org.junit.Test;

import java.util.List;

import static org.junit.Assert.*;

/**
 * JUnit 4 test cases for ChatService.
 * Verifies session creation, message persistence, and safe history retrieval.
 *
 * @author Shengjie Liu
 */
public class ChatServiceTests {

    /**
     * The ChatService instance under test.
     */
    private ChatService chatService;
    /**
     * A fake DAO to capture chat history interactions.
     */
    private FakeHistoryDao dao;

    /**
     * Prepare a new ChatService with a FakeHistoryDao before each test.
     */
    @Before
    public void setUp() {
        dao = new FakeHistoryDao();
        chatService = new ChatService(dao, "TEST");
    }

    /**
     * Ensures that newAsk() creates a new session,
     * persists both user prompt and engine response,
     * and increments the session list.
     */
    @Test
    public void newAsk_createsSessionAndPersists() {
        var response = chatService.newAsk("Hi");
        assertNotNull(response);

        int sessionId = response.getSessionId();
        assertEquals(List.of("Hi", "echo: Hi"),
                dao.getChatHistoryBySessionId(sessionId));
        assertEquals(1, chatService.getAllSessionId().size());
    }

    /**
     * Verifies getChatHistoryBySessionId() returns a safe copy
     * so external modifications do not affect DAO data.
     */
    @Test
    public void getChatHistory_returnsSafeCopy() {
        int id = chatService.newAsk("original").getSessionId();
        var history = chatService.getChatHistoryBySessionId(id);
        history.add("tamper");
        assertFalse(dao.getChatHistoryBySessionId(id).contains("tamper"));
    }
}
