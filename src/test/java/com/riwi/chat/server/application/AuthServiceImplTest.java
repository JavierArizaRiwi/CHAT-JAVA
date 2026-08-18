package com.riwi.chat.server.application;

import com.riwi.chat.server.domain.exception.BusinessException;
import com.riwi.chat.server.domain.model.User;
import com.riwi.chat.server.domain.repository.UserRepository;
import com.riwi.chat.server.infrastructure.security.Sha256PasswordEncoder;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class AuthServiceImplTest {
    @Test
    void registersAndAuthenticatesUser() {
        UserRepository repository = new InMemoryUserRepository();
        AuthService service = new AuthServiceImpl(repository, new Sha256PasswordEncoder());

        service.register("coder", "1234");

        assertDoesNotThrow(() -> service.validateLogin("coder", "1234"));
    }

    @Test
    void rejectsDuplicatedUsername() {
        UserRepository repository = new InMemoryUserRepository();
        AuthService service = new AuthServiceImpl(repository, new Sha256PasswordEncoder());

        service.register("coder", "1234");

        assertThrows(BusinessException.class, () -> service.register("coder", "abcd"));
    }

    private static class InMemoryUserRepository implements UserRepository {
        private final Map<String, User> users = new HashMap<>();
        private long sequence = 1;

        @Override
        public User save(User user) {
            User saved = new User(sequence++, user.username(), user.passwordHash(), user.createdAt());
            users.put(saved.username().toLowerCase(), saved);
            return saved;
        }

        @Override
        public Optional<User> findByUsername(String username) {
            return Optional.ofNullable(users.get(username.toLowerCase()));
        }
    }
}
