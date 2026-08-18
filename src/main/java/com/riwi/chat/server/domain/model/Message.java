package com.riwi.chat.server.domain.model;

import java.time.LocalDateTime;

public record Message(Long id, String sender, String content, LocalDateTime sentAt) {}
