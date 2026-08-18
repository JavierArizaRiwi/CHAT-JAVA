package com.riwi.chat.client.controller;

import com.riwi.chat.client.model.ChatModel;
import com.riwi.chat.client.network.*;
import com.riwi.chat.client.view.ChatView;
import com.riwi.chat.shared.*;

import javax.swing.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.List;

/**
 * Controlador MVC: coordina la vista, el modelo y el cliente de red.
 */
public class ChatController implements ChatEventListener {
    private final ChatModel model;
    private final ChatView view;
    private ChatClient client;

    public ChatController(ChatModel model, ChatView view) {
        this.model = model;
        this.view = view;
    }

    public void start(String host, int port) {
        client = new ChatClient(host, port, this);

        try {
            client.connect();
        } catch (RuntimeException exception) {
            view.error(exception.getMessage());
            return;
        }

        view.onRegister(event ->
                client.send(ChatRequest.register(view.username(), view.password()))
        );

        view.onLogin(event -> {
            model.setUsername(view.username());
            client.send(ChatRequest.login(view.username(), view.password()));
        });

        view.onSend(event -> {
            if (!view.message().isBlank()) {
                client.send(ChatRequest.message(view.message()));
                view.clearInput();
            }
        });

        view.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent event) {
                client.disconnect();
            }
        });

        view.setVisible(true);
    }

    @Override
    public void onSuccess(String message) {
        swing(() -> {
            if ("LOGIN_OK".equals(message)) {
                view.showChat();
            } else {
                view.info(message);
            }
        });
    }

    @Override
    public void onError(String message) {
        swing(() -> view.error(message));
    }

    @Override
    public void onMessage(ChatMessageDto message) {
        model.addMessage(message);
        swing(() -> view.appendMessage(message));
    }

    @Override
    public void onUsers(List<String> users) {
        model.replaceUsers(users);
        swing(() -> view.renderUsers(model.getUsers()));
    }

    @Override
    public void onHistory(List<ChatMessageDto> messages) {
        model.replaceMessages(messages);
        swing(() -> view.renderHistory(model.getMessages()));
    }

    @Override
    public void onDisconnected() {
        swing(() -> view.error("La conexión con el servidor se cerró."));
    }

    private void swing(Runnable action) {
        SwingUtilities.invokeLater(action);
    }
}
