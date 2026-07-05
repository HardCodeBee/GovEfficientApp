package com.example.govefficientapp.Model.ChatHistoryDAO;

import java.util.*;

/**
 * In-memory DAO for storing and retrieving chat history per user session.
 * Uses a simple Map as the backend storage, keyed by session ID.
 * @author Boliang Liu
 */
public final class ChatHistoryDAO implements ChatHistoryDAOInterface {
    /**
     * Internal storage mapping session IDs to a list of prompt/answer entries.
     */
    private final Map<Integer, List<String>> chatHistoryMap = new HashMap<>();

    /**
     * Saves a prompt and its corresponding answer under the given session.
     * If the session does not exist, it will be created.
     *
     * @param sessionId the unique identifier of the chat session
     * @param prompt    the user's prompt text
     * @param answer    the system's answer text
     */
    @Override
    public void save(int sessionId, String prompt, String answer) {
        chatHistoryMap
                .computeIfAbsent(sessionId, k -> new ArrayList<>()) // create list if missing
                .add(prompt + "\n" + answer);                       // store as single concatenated entry
    }

    /**
     * Loads the entire chat history for the specified session.
     *
     * @param sessionId the identifier of the chat session to retrieve
     * @return a List of prompt/answer entries, or an empty List if none exist
     */
    @Override
    public List<String> loadSession(int sessionId) {
        return chatHistoryMap.getOrDefault(sessionId, List.of());
    }

    /**
     * Retrieves all session IDs that have stored chat history.
     *
     * @return an ArrayList of session IDs currently in the database
     */
    @Override
    public ArrayList<Integer> getAllSessionId() {
        // Return a modifiable list of keys (session IDs)
        return new ArrayList<>(chatHistoryMap.keySet());
    }

    /**
     * Retrieves the chat history entries for a given session as an ArrayList.
     *
     * @param sessionId the identifier of the session
     * @return an ArrayList of entries; empty if the session is not found
     */
    @Override
    public ArrayList<String> getChatHistoryBySessionId(int sessionId) {
        // Wrap the result in a new ArrayList to ensure mutability
        return new ArrayList<>(chatHistoryMap.getOrDefault(sessionId, Collections.emptyList()));
    }

    /**
     * Saves a prompt and answer pair without a provided session ID.
     * Generates a new session ID based on the current number of sessions.
     *
     * @param prompt the user's prompt
     * @param answer the system's answer
     * @return the newly generated session ID
     */
    @Override
    public int saveWithoutId(String prompt, String answer) {
        // Generate a new session ID (next integer)
        int sessionId = chatHistoryMap.size() + 1;
        // Delegate to save() to store the entry
        save(sessionId, prompt, answer);
        return sessionId;
    }
}
