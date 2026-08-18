package com.riwi.chat.server.application;

public interface AuthService {
    void register(String username, String password);
    void validateLogin(String username, String password);
}
