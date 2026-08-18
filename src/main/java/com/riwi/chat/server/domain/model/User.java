package com.riwi.chat.server.domain.model;

import java.time.LocalDateTime;

public record User(Long id, String username, String passwordHash, LocalDateTime createdAt) {}
