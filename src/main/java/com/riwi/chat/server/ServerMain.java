package com.riwi.chat.server;

import com.riwi.chat.server.application.*;
import com.riwi.chat.server.domain.exception.BusinessException;
import com.riwi.chat.server.domain.repository.*;
import com.riwi.chat.server.domain.security.PasswordEncoder;
import com.riwi.chat.server.infrastructure.database.*;
import com.riwi.chat.server.infrastructure.network.*;
import com.riwi.chat.server.infrastructure.repository.*;
import com.riwi.chat.server.infrastructure.security.Sha256PasswordEncoder;
import com.riwi.chat.shared.*;

import java.util.Map;

/**
 * Punto de composición manual de dependencias.
 */
public class ServerMain {
    public static void main(String[] args) {
        ConnectionProvider connections = new H2ConnectionProvider(
                "jdbc:h2:file:./data/riwi_chat;AUTO_SERVER=TRUE"
        );
        new DatabaseInitializer(connections).initialize();

        UserRepository users = new JdbcUserRepository(connections);
        MessageRepository messages = new JdbcMessageRepository(connections);
        PasswordEncoder encoder = new Sha256PasswordEncoder();

        AuthService authService = new AuthServiceImpl(users, encoder);
        ChatService chatService = new ChatServiceImpl(messages);
        SessionRegistry sessions = new SessionRegistry();

        RequestHandler register = (request, session) -> {
            authService.register(request.getUsername(), request.getPassword());
            session.send(ChatResponse.success("Usuario registrado correctamente."));
        };

        RequestHandler login = (request, session) -> {
            if (session.isAuthenticated()) {
                throw new BusinessException("Ya existe una sesión iniciada.");
            }

            authService.validateLogin(request.getUsername(), request.getPassword());
            sessions.add(request.getUsername(), session);
            session.authenticate(request.getUsername());

            session.send(ChatResponse.success("LOGIN_OK"));
            session.send(ChatResponse.history(chatService.getHistory()));
            sessions.broadcastUsers();
        };

        RequestHandler sendMessage = (request, session) -> {
            if (!session.isAuthenticated()) {
                throw new BusinessException("Debes iniciar sesión.");
            }

            ChatMessageDto message = chatService.createMessage(
                    session.getUsername(), request.getContent()
            );
            sessions.broadcast(ChatResponse.message(message));
        };

        RequestHandler logout = (request, session) -> {
            sessions.remove(session.getUsername());
            sessions.broadcastUsers();
        };

        RequestHandlerFactory factory = new RequestHandlerFactory(Map.of(
                RequestType.REGISTER, register,
                RequestType.LOGIN, login,
                RequestType.SEND_MESSAGE, sendMessage,
                RequestType.LOGOUT, logout
        ));

        new ChatServer(5000, sessions, factory).start();
    }
}
