package com.example.govefficientapp.Model.ChatHistoryDAO;

import java.util.ArrayList;
import java.util.List;

/**
 * Interface defining operations for managing chat history per session.
 * <p>
 * Supports saving and loading of prompt/answer pairs, session ID generation,
 * and retrieval of available session identifiers.
 * @author Boliang Liu
 */
public interface ChatHistoryDAOInterface {

    /**
     * Saves a prompt and corresponding answer under the specified session ID.
     * <p>
     * If the session does not already exist, it will be created.
     *
     * @param sessionId the unique identifier of the chat session
     * @param prompt    the user's input text
     * @param answer    the system's response text
     */
    void save(int sessionId, String prompt, String answer);

    /**
     * Loads all prompt/answer entries for a given session.
     *
     * @param sessionId the identifier of the session to retrieve
     * @return a List of stored prompt/answer strings; returns an empty List if none found
     */
    List<String> loadSession(int sessionId);

    /**
     * Retrieves all session IDs that currently have stored chat history.
     *
     * @return an ArrayList of session identifiers
     */
    ArrayList<Integer> getAllSessionId();

    /**
     * Retrieves the chat history entries for a specific session.
     * <p>
     * This method returns a mutable ArrayList to allow further manipulation if needed.
     *
     * @param sessionId the identifier of the session to query
     * @return an ArrayList of prompt/answer entries; empty if session not found
     */
    ArrayList<String> getChatHistoryBySessionId(int sessionId);

    /**
     * Saves a prompt and answer pair without a provided session ID.
     * <p>
     * A new session ID is generated automatically (e.g., next available integer).
     *
     * @param prompt the user's input text
     * @param answer the system's response text
     * @return the generated session ID under which the entry was saved
     */
    int saveWithoutId(String prompt, String answer);
}
