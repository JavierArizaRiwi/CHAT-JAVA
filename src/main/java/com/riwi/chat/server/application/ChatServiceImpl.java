package com.riwi.chat.server.application;

import com.riwi.chat.server.domain.exception.BusinessException;
import com.riwi.chat.server.domain.model.Message;
import com.riwi.chat.server.domain.repository.MessageRepository;
import com.riwi.chat.shared.ChatMessageDto;

import java.time.LocalDateTime;
import java.util.List;

public class ChatServiceImpl implements ChatService {
    private final MessageRepository messageRepository;

    public ChatServiceImpl(MessageRepository messageRepository) {
        this.messageRepository = messageRepository;
    }

    @Override
    public ChatMessageDto createMessage(String sender, String content) {
        if (content == null || content.isBlank()) {
            throw new BusinessException("No se puede enviar un mensaje vacío.");
        }
        if (content.trim().length() > 500) {
            throw new BusinessException("El mensaje no puede superar 500 caracteres.");
        }

        Message saved = messageRepository.save(
                new Message(null, sender, content.trim(), LocalDateTime.now())
        );
        return toDto(saved);
    }

    @Override
    public List<ChatMessageDto> getHistory() {
        return messageRepository.findLast(50).stream().map(this::toDto).toList();
    }

    private ChatMessageDto toDto(Message message) {
        return new ChatMessageDto(message.sender(), message.content(), message.sentAt());
    }
}
