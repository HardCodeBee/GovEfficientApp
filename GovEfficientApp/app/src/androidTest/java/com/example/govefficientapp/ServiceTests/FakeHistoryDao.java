package com.example.govefficientapp.ServiceTests;

import com.example.govefficientapp.Model.ChatHistoryDAO.ChatHistoryDAOInterface;

import java.util.*;


final class FakeHistoryDao implements ChatHistoryDAOInterface {

    private final Map<Integer, List<String>> storage = new HashMap<>();
    private int nextId = 1;

    @Override
    public void save(int sessionId, String prompt, String answer) {
        storage.computeIfAbsent(sessionId, k -> new ArrayList<>())
                .addAll(List.of(prompt, answer));
    }

    @Override
    public List<String> loadSession(int sessionId) {
        return storage.getOrDefault(sessionId, List.of());
    }

    @Override
    public ArrayList<Integer> getAllSessionId() {
        return new ArrayList<>(storage.keySet());
    }

    @Override
    public ArrayList<String> getChatHistoryBySessionId(int sessionId) {
        return new ArrayList<>(storage.getOrDefault(sessionId, List.of()));
    }

    @Override
    public int saveWithoutId(String prompt, String answer) {
        int id = nextId++;
        save(id, prompt, answer);
        return id;
    }
}
