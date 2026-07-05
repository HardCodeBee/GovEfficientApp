package com.example.govefficientapp.ChatEngineTest;


import org.junit.Test;
import static org.junit.Assert.*;

import com.example.govefficientapp.Model.ChatEngine.providers.OpenAIChatEngine;

public class OpenAIChatEngineTest {

    @Test
    public void testReplyNotNullOrEmpty() {
        OpenAIChatEngine engine = new OpenAIChatEngine();
        String response = engine.reply("Hello, world!");
        assertNotNull("reply() should never return null", response);
        assertFalse("reply() should not return an empty string",
                response.trim().isEmpty());
    }
}
