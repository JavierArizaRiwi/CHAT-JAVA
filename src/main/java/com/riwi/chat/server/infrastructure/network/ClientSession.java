package com.riwi.chat.server.infrastructure.network;

import com.riwi.chat.shared.ChatResponse;
import com.riwi.chat.shared.JsonSupport;

import java.io.PrintWriter;

public class ClientSession {
    private final PrintWriter writer;
    private String username;

    public ClientSession(PrintWriter writer) {
        this.writer = writer;
    }

    public synchronized void send(ChatResponse response) {
        writer.println(JsonSupport.toJson(response));
    }

    public boolean isAuthenticated() { return username != null; }
    public String getUsername() { return username; }
    public void authenticate(String username) { this.username = username; }
}
