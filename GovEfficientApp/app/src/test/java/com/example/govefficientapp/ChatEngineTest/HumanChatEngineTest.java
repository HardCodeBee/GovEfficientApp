package com.example.govefficientapp.ChatEngineTest;


import org.junit.Test;
import static org.junit.Assert.*;

import com.example.govefficientapp.Model.ChatEngine.providers.HumanChatEngine;

public class HumanChatEngineTest {

    @Test
    public void testReplyReturnsNull() {
        HumanChatEngine engine = new HumanChatEngine();
        assertNull("HumanChatEngine.reply() should return null by default",
                engine.reply("anything"));
    }
}
