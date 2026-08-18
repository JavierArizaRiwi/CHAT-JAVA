package com.riwi.chat.client.network;

import com.riwi.chat.shared.*;

import java.io.*;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

public class ChatClient {
    private final String host;
    private final int port;
    private final ChatEventListener listener;

    private Socket socket;
    private BufferedReader reader;
    private PrintWriter writer;

    public ChatClient(String host, int port, ChatEventListener listener) {
        this.host = host;
        this.port = port;
        this.listener = listener;
    }

    public void connect() {
        try {
            socket = new Socket(host, port);
            reader = new BufferedReader(new InputStreamReader(
                    socket.getInputStream(), StandardCharsets.UTF_8
            ));
            writer = new PrintWriter(new OutputStreamWriter(
                    socket.getOutputStream(), StandardCharsets.UTF_8
            ), true);

            Thread thread = new Thread(this::listen, "server-listener");
            thread.setDaemon(true);
            thread.start();
        } catch (IOException exception) {
            throw new IllegalStateException("No fue posible conectarse al servidor.", exception);
        }
    }

    public void send(ChatRequest request) {
        writer.println(JsonSupport.toJson(request));
    }

    public void disconnect() {
        try {
            if (socket != null && !socket.isClosed()) {
                send(ChatRequest.logout());
                socket.close();
            }
        } catch (IOException ignored) {
        }
    }

    private void listen() {
        try {
            String line;
            while ((line = reader.readLine()) != null) {
                dispatch(JsonSupport.fromJson(line, ChatResponse.class));
            }
        } catch (IOException exception) {
            listener.onDisconnected();
        }
    }

    private void dispatch(ChatResponse response) {
        switch (response.getType()) {
            case SUCCESS -> listener.onSuccess(response.getMessage());
            case ERROR -> listener.onError(response.getMessage());
            case MESSAGE -> listener.onMessage(response.getChatMessage());
            case CONNECTED_USERS -> listener.onUsers(response.getConnectedUsers());
            case HISTORY -> listener.onHistory(response.getHistory());
        }
    }
}
