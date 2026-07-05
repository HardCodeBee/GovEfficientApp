package com.example.govefficientapp.Model.ChatEngine.providers;

import com.example.govefficientapp.Model.ChatEngine.ChatEngine;

/**
 * A ChatEngine implementation that delegates responses to a human operator.
 * <p>
 * Useful for scenarios where automated generation is not desired or needs human oversight.
 * @author Boliang Liu
 */
public final class HumanChatEngine implements ChatEngine {

    /**
     * Constructs a new HumanChatEngine.
     * <p>
     * Any initialization for human fallback logic can be done here.
     */
    public HumanChatEngine() {
        // No special setup required for human engine
    }

    /**
     * Returns a human-provided reply to the given prompt.
     * <p>
     * This implementation returns null by default; actual human integration
     * should override this method or intercept null values.
     *
     * @param prompt the user's input text
     * @return the human-written reply, or null if not yet provided
     */
    @Override
    public String reply(String prompt) {
        // TODO: integrate with human operator UI or queue
        return null;
    }
}
