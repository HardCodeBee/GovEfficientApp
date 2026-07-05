package com.example.govefficientapp.ChatEngineTest;


import org.junit.Test;
import static org.junit.Assert.*;

import com.example.govefficientapp.Model.ChatEngine.ChatEngine;
import com.example.govefficientapp.Model.ChatEngine.ChatEngineFactory;
import com.example.govefficientapp.Model.ChatEngine.providers.OpenAIChatEngine;
import com.example.govefficientapp.Model.ChatEngine.providers.HumanChatEngine;

public class ChatEngineFactoryTest {

    @Test
    public void testOfOpenAIUpperCase() {
        ChatEngine engine = ChatEngineFactory.of("OPENAI");
        assertTrue(engine instanceof OpenAIChatEngine);
    }

    @Test
    public void testOfOpenAILowerCase() {
        ChatEngine engine = ChatEngineFactory.of("openai");
        assertTrue(engine instanceof OpenAIChatEngine);
    }

    @Test
    public void testOfHumanUpperCase() {
        ChatEngine engine = ChatEngineFactory.of("HUMAN");
        assertTrue(engine instanceof HumanChatEngine);
    }

    @Test
    public void testOfHumanLowerCase() {
        ChatEngine engine = ChatEngineFactory.of("human");
        assertTrue(engine instanceof HumanChatEngine);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testOfUnknownThrows() {
        ChatEngineFactory.of("foo");
    }
}
