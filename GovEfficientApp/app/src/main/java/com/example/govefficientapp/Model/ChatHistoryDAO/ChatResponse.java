package com.example.govefficientapp.Model.ChatHistoryDAO;

/**
 * Represents a response from the chat system, including the generated answer
 * and the session ID associated with this response.
 * @author Boliang Liu
 */
public class ChatResponse {
    /**
     * The text of the system's answer to the user's prompt.
     */
    private final String answer;

    /**
     * The identifier of the chat session to which this response belongs.
     */
    private final int sessionId;

    /**
     * Constructs a ChatResponse with the given answer and session ID.
     *
     * @param answer    the system-generated answer text
     * @param sessionId the ID of the chat session
     */
    public ChatResponse(String answer, int sessionId) {
        this.answer = answer;
        this.sessionId = sessionId;
    }

    /**
     * Returns the answer text of this chat response.
     *
     * @return the response text
     */
    public String getAnswer() {
        return answer;
    }

    /**
     * Returns the session ID associated with this chat response.
     *
     * @return the session ID
     */
    public int getSessionId() {
        return sessionId;
    }
}
