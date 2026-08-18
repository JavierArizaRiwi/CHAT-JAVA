package com.riwi.chat.server.infrastructure.network;

import com.riwi.chat.server.domain.exception.BusinessException;
import com.riwi.chat.shared.ChatResponse;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class SessionRegistry {
    private final Map<String, ClientSession> sessions = new ConcurrentHashMap<>();

    public void add(String username, ClientSession session) {
        if (sessions.putIfAbsent(username.toLowerCase(), session) != null) {
            throw new BusinessException("Ese usuario ya se encuentra conectado.");
        }
    }

    public void remove(String username) {
        if (username != null) {
            sessions.remove(username.toLowerCase());
        }
    }

    public void broadcast(ChatResponse response) {
        sessions.values().forEach(session -> session.send(response));
    }

    public void broadcastUsers() {
        List<String> users = sessions.values().stream()
                .map(ClientSession::getUsername)
                .sorted(String.CASE_INSENSITIVE_ORDER)
                .toList();

        broadcast(ChatResponse.users(users));
    }
}
