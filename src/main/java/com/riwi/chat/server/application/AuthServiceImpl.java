package com.riwi.chat.server.application;

import com.riwi.chat.server.domain.exception.BusinessException;
import com.riwi.chat.server.domain.model.User;
import com.riwi.chat.server.domain.repository.UserRepository;
import com.riwi.chat.server.domain.security.PasswordEncoder;

import java.time.LocalDateTime;

public class AuthServiceImpl implements AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void register(String username, String password) {
        validateData(username, password);

        if (userRepository.findByUsername(username).isPresent()) {
            throw new BusinessException("El nombre de usuario ya está registrado.");
        }

        userRepository.save(new User(
                null,
                username.trim(),
                passwordEncoder.encode(password),
                LocalDateTime.now()
        ));
    }

    @Override
    public void validateLogin(String username, String password) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new BusinessException("Usuario o contraseña incorrectos."));

        if (!passwordEncoder.matches(password, user.passwordHash())) {
            throw new BusinessException("Usuario o contraseña incorrectos.");
        }
    }

    private void validateData(String username, String password) {
        if (username == null || username.trim().length() < 3) {
            throw new BusinessException("El usuario debe tener al menos 3 caracteres.");
        }
        if (password == null || password.length() < 4) {
            throw new BusinessException("La contraseña debe tener al menos 4 caracteres.");
        }
    }
}
