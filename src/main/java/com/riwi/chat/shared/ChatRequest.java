package com.riwi.chat.shared;

/**
 * DTO enviado del cliente al servidor.
 * Se usa una clase única para mantener el ejemplo pequeño.
 */
public class ChatRequest {
    private RequestType type;
    private String username;
    private String password;
    private String content;

    public ChatRequest() {
        // Constructor requerido por Jackson.
    }

    public static ChatRequest register(String username, String password) {
        ChatRequest request = new ChatRequest();
        request.type = RequestType.REGISTER;
        request.username = username;
        request.password = password;
        return request;
    }

    public static ChatRequest login(String username, String password) {
        ChatRequest request = new ChatRequest();
        request.type = RequestType.LOGIN;
        request.username = username;
        request.password = password;
        return request;
    }

    public static ChatRequest message(String content) {
        ChatRequest request = new ChatRequest();
        request.type = RequestType.SEND_MESSAGE;
        request.content = content;
        return request;
    }

    public static ChatRequest logout() {
        ChatRequest request = new ChatRequest();
        request.type = RequestType.LOGOUT;
        return request;
    }

    public RequestType getType() { return type; }
    public void setType(RequestType type) { this.type = type; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
}
