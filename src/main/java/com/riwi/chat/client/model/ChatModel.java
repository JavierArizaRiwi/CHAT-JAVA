package com.riwi.chat.client.model;

import com.riwi.chat.shared.ChatMessageDto;
import java.util.ArrayList;
import java.util.List;

public class ChatModel {
    private String username;
    private final List<ChatMessageDto> messages = new ArrayList<>();
    private final List<String> users = new ArrayList<>();

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public List<ChatMessageDto> getMessages() { return List.copyOf(messages); }
    public void replaceMessages(List<ChatMessageDto> values) {
        messages.clear();
        messages.addAll(values);
    }
    public void addMessage(ChatMessageDto message) { messages.add(message); }

    public List<String> getUsers() { return List.copyOf(users); }
    public void replaceUsers(List<String> values) {
        users.clear();
        users.addAll(values);
    }
}
