package com.riwi.chat.client.network;

import com.riwi.chat.shared.ChatMessageDto;
import java.util.List;

/**
 * Observer del lado cliente.
 */
public interface ChatEventListener {
    void onSuccess(String message);
    void onError(String message);
    void onMessage(ChatMessageDto message);
    void onUsers(List<String> users);
    void onHistory(List<ChatMessageDto> messages);
    void onDisconnected();
}
