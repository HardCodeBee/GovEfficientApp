package com.example.govefficientapp.Model.ChatEngine;

/**
 * Interface defining the contract for any engine capable of generating a chat reply.
 * <p>
 * Implementations may vary: from simple echo engines to complex AI-driven models.
 * @author Boliang Liu
 */
public interface ChatEngine {

    /**
     * Generates a response to the given user prompt.
     *
     * @param prompt the user's input text for which a reply is requested
     * @return the generated reply text
     */
    String reply(String prompt);
}