package com.riwi.chat.server.infrastructure.security;

import com.riwi.chat.server.domain.security.PasswordEncoder;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.HexFormat;

/**
 * Ejemplo académico. En producción conviene BCrypt o Argon2.
 */
public class Sha256PasswordEncoder implements PasswordEncoder {
    @Override
    public String encode(String rawPassword) {
        try {
            byte[] bytes = MessageDigest.getInstance("SHA-256")
                    .digest(rawPassword.getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(bytes);
        } catch (Exception exception) {
            throw new IllegalStateException("No fue posible codificar la contraseña.", exception);
        }
    }

    @Override
    public boolean matches(String rawPassword, String encodedPassword) {
        return encode(rawPassword).equals(encodedPassword);
    }
}
