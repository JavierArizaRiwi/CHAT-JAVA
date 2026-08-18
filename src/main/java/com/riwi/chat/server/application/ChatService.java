package com.riwi.chat.server.application;

import com.riwi.chat.shared.ChatMessageDto;
import java.util.List;

public interface ChatService {
    ChatMessageDto createMessage(String sender, String content);
    List<ChatMessageDto> getHistory();
}
