package com.riwi.chat.server.infrastructure.repository;

import com.riwi.chat.server.domain.model.Message;
import com.riwi.chat.server.domain.repository.MessageRepository;
import com.riwi.chat.server.infrastructure.database.ConnectionProvider;

import java.sql.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class JdbcMessageRepository implements MessageRepository {
    private final ConnectionProvider connectionProvider;

    public JdbcMessageRepository(ConnectionProvider connectionProvider) {
        this.connectionProvider = connectionProvider;
    }

    @Override
    public Message save(Message message) {
        String sql = "INSERT INTO messages(sender_username, content, sent_at) VALUES (?, ?, ?)";

        try (Connection connection = connectionProvider.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            statement.setString(1, message.sender());
            statement.setString(2, message.content());
            statement.setTimestamp(3, Timestamp.valueOf(message.sentAt()));
            statement.executeUpdate();

            try (ResultSet keys = statement.getGeneratedKeys()) {
                keys.next();
                return new Message(keys.getLong(1), message.sender(), message.content(), message.sentAt());
            }
        } catch (SQLException exception) {
            throw new IllegalStateException("No fue posible guardar el mensaje.", exception);
        }
    }

    @Override
    public List<Message> findLast(int limit) {
        String sql = "SELECT * FROM messages ORDER BY sent_at DESC LIMIT ?";
        List<Message> messages = new ArrayList<>();

        try (Connection connection = connectionProvider.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, limit);

            try (ResultSet result = statement.executeQuery()) {
                while (result.next()) {
                    messages.add(new Message(
                            result.getLong("id"),
                            result.getString("sender_username"),
                            result.getString("content"),
                            result.getTimestamp("sent_at").toLocalDateTime()
                    ));
                }
            }

            Collections.reverse(messages);
            return messages;
        } catch (SQLException exception) {
            throw new IllegalStateException("No fue posible consultar el historial.", exception);
        }
    }
}
