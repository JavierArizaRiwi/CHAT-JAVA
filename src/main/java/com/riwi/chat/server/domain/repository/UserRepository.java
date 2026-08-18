package com.riwi.chat.server.domain.repository;

import com.riwi.chat.server.domain.model.User;
import java.util.Optional;

/**
 * Contrato de persistencia. La aplicación no conoce JDBC directamente.
 */
public interface UserRepository {
    User save(User user);
    Optional<User> findByUsername(String username);
}
