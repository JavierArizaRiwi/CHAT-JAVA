package com.riwi.chat.server.infrastructure.network;

import com.riwi.chat.shared.ChatRequest;

@FunctionalInterface
public interface RequestHandler {
    void handle(ChatRequest request, ClientSession session);
}
