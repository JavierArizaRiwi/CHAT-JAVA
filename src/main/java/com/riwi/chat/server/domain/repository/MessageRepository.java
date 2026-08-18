package com.riwi.chat.server.domain.repository;

import com.riwi.chat.server.domain.model.Message;
import java.util.List;

public interface MessageRepository {
    Message save(Message message);
    List<Message> findLast(int limit);
}
