package com.riwi.chat.server.infrastructure.network;

import com.riwi.chat.server.domain.exception.BusinessException;
import com.riwi.chat.shared.ChatRequest;
import com.riwi.chat.shared.ChatResponse;
import com.riwi.chat.shared.JsonSupport;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ChatServer {
    private final int port;
    private final SessionRegistry sessions;
    private final RequestHandlerFactory factory;
    private final ExecutorService pool = Executors.newFixedThreadPool(50);

    public ChatServer(int port, SessionRegistry sessions, RequestHandlerFactory factory) {
        this.port = port;
        this.sessions = sessions;
        this.factory = factory;
    }

    public void start() {
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Servidor listo en el puerto " + port);

            while (true) {
                Socket socket = serverSocket.accept();
                pool.submit(() -> attend(socket));
            }
        } catch (IOException exception) {
            throw new IllegalStateException("No fue posible iniciar el servidor.", exception);
        }
    }

    private void attend(Socket socket) {
        ClientSession session = null;

        try (
                socket;
                BufferedReader reader = new BufferedReader(
                        new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8)
                );
                PrintWriter writer = new PrintWriter(
                        new OutputStreamWriter(socket.getOutputStream(), StandardCharsets.UTF_8), true
                )
        ) {
            session = new ClientSession(writer);
            String line;

            while ((line = reader.readLine()) != null) {
                try {
                    ChatRequest request = JsonSupport.fromJson(line, ChatRequest.class);
                    factory.get(request.getType()).handle(request, session);
                } catch (BusinessException exception) {
                    session.send(ChatResponse.error(exception.getMessage()));
                } catch (Exception exception) {
                    exception.printStackTrace();
                    session.send(ChatResponse.error("Ocurrió un error interno."));
                }
            }
        } catch (IOException exception) {
            System.out.println("Un cliente se desconectó.");
        } finally {
            if (session != null && session.isAuthenticated()) {
                sessions.remove(session.getUsername());
                sessions.broadcastUsers();
            }
        }
    }
}
