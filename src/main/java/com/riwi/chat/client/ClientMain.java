package com.riwi.chat.client;

import com.riwi.chat.client.controller.ChatController;
import com.riwi.chat.client.model.ChatModel;
import com.riwi.chat.client.view.ChatView;

import javax.swing.*;

public class ClientMain {
    // Para otros computadores de la red, reemplazar localhost por la IP del servidor.
    private static final String SERVER_HOST = "localhost";
    private static final int SERVER_PORT = 5000;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ChatController controller = new ChatController(
                    new ChatModel(),
                    new ChatView()
            );
            controller.start(SERVER_HOST, SERVER_PORT);
        });
    }
}
