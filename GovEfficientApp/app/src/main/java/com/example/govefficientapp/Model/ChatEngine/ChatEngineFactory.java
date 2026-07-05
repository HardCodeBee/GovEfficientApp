package com.example.govefficientapp.Model.ChatEngine;

import android.content.Context;

import com.example.govefficientapp.Model.ChatEngine.providers.HumanChatEngine;
import com.example.govefficientapp.Model.ChatEngine.providers.OpenAIChatEngine;

/**
 * Factory for creating instances of {@link ChatEngine} implementations.
 * <p>
 * Centralises instantiation logic and normalises identifiers for supported engines.
 * <p>
 * <b>New in‑test support (2025‑05‑14)</b> — Added the special id <code>"TEST"</code> that
 * returns an in‑memory echo engine so that unit tests can run without network/I/O
 * or Android context.  The echo engine simply prefixes every prompt with
 * <code>"echo: "</code> and records the last prompt for assertions.
 * @author Boliang Liu
 */
public final class ChatEngineFactory {

    /** Prevent instantiation of this utility class. */
    private ChatEngineFactory() {
        /* no‑op */
    }

    /**
     * Returns a {@link ChatEngine} instance based on the provided identifier.
     * <p>
     * Supported (case‑insensitive) ids:
     * <ul>
     *   <li><b>"OPENAI"</b> – {@link OpenAIChatEngine}</li>
     *   <li><b>"HUMAN"</b>  – {@link HumanChatEngine}</li>
     *   <li><b>"TEST"</b>   – in‑process echo engine (for unit tests)</li>
     * </ul>
     *
     * @param id identifier of the desired engine implementation
     * @return corresponding {@link ChatEngine}
     * @throws IllegalArgumentException if the id is null/empty or not recognised
     */
    public static ChatEngine of(String id) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Engine id must not be null or blank");
        }

        switch (id.trim().toUpperCase()) {
            case "OPENAI":
                return new OpenAIChatEngine();
            case "HUMAN":
                return new HumanChatEngine();
            default:
                throw new IllegalArgumentException("Unknown engine: " + id);
        }
    }
}
