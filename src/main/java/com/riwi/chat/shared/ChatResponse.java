package com.riwi.chat.shared;

import java.util.ArrayList;
import java.util.List;

public class ChatResponse {
    private ResponseType type;
    private String message;
    private ChatMessageDto chatMessage;
    private List<String> connectedUsers = new ArrayList<>();
    private List<ChatMessageDto> history = new ArrayList<>();

    public ChatResponse() {}

    public static ChatResponse success(String message) {
        ChatResponse response = new ChatResponse();
        response.type = ResponseType.SUCCESS;
        response.message = message;
        return response;
    }

    public static ChatResponse error(String message) {
        ChatResponse response = new ChatResponse();
        response.type = ResponseType.ERROR;
        response.message = message;
        return response;
    }

    public static ChatResponse message(ChatMessageDto message) {
        ChatResponse response = new ChatResponse();
        response.type = ResponseType.MESSAGE;
        response.chatMessage = message;
        return response;
    }

    public static ChatResponse users(List<String> users) {
        ChatResponse response = new ChatResponse();
        response.type = ResponseType.CONNECTED_USERS;
        response.connectedUsers = users;
        return response;
    }

    public static ChatResponse history(List<ChatMessageDto> history) {
        ChatResponse response = new ChatResponse();
        response.type = ResponseType.HISTORY;
        response.history = history;
        return response;
    }

    public ResponseType getType() { return type; }
    public void setType(ResponseType type) { this.type = type; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public ChatMessageDto getChatMessage() { return chatMessage; }
    public void setChatMessage(ChatMessageDto chatMessage) { this.chatMessage = chatMessage; }
    public List<String> getConnectedUsers() { return connectedUsers; }
    public void setConnectedUsers(List<String> connectedUsers) { this.connectedUsers = connectedUsers; }
    public List<ChatMessageDto> getHistory() { return history; }
    public void setHistory(List<ChatMessageDto> history) { this.history = history; }
}
