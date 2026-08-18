package com.riwi.chat.shared;

import java.time.LocalDateTime;

public class ChatMessageDto {
    private String sender;
    private String content;
    private LocalDateTime sentAt;

    public ChatMessageDto() {}

    public ChatMessageDto(String sender, String content, LocalDateTime sentAt) {
        this.sender = sender;
        this.content = content;
        this.sentAt = sentAt;
    }

    public String getSender() { return sender; }
    public void setSender(String sender) { this.sender = sender; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    public LocalDateTime getSentAt() { return sentAt; }
    public void setSentAt(LocalDateTime sentAt) { this.sentAt = sentAt; }
}
