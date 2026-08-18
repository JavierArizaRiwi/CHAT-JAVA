package com.riwi.chat.server.domain.security;

/**
 * Strategy: permite cambiar el algoritmo sin modificar AuthService.
 */
public interface PasswordEncoder {
    String encode(String rawPassword);
    boolean matches(String rawPassword, String encodedPassword);
}
