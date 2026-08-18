package com.riwi.chat.client;

import com.riwi.chat.client.controller.ChatController;
import com.riwi.chat.client.model.ChatModel;
import com.riwi.chat.client.view.ChatView;

import javax.swing.SwingUtilities;

public class ClientMain {

    // Para probar en el mismo computador puedes usar localhost.
    // Para otro computador de la LAN usa 10.1.40.52.
    private static final String SERVER_HOST = "10.1.40.52";
    private static final int SERVER_PORT = 5000;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {

            ChatModel model = new ChatModel();
            ChatView view = new ChatView();

            ChatController controller =
                    new ChatController(model, view);

            controller.start(
                    SERVER_HOST,
                    SERVER_PORT
            );
        });
    }
}