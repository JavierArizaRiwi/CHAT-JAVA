package com.riwi.chat.server.infrastructure.repository;

import com.riwi.chat.server.domain.model.User;
import com.riwi.chat.server.domain.repository.UserRepository;
import com.riwi.chat.server.infrastructure.database.ConnectionProvider;

import java.sql.*;
import java.util.Optional;

public class JdbcUserRepository implements UserRepository {
    private final ConnectionProvider connectionProvider;

    public JdbcUserRepository(ConnectionProvider connectionProvider) {
        this.connectionProvider = connectionProvider;
    }

    @Override
    public User save(User user) {
        String sql = "INSERT INTO users(username, password_hash, created_at) VALUES (?, ?, ?)";

        try (Connection connection = connectionProvider.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            statement.setString(1, user.username());
            statement.setString(2, user.passwordHash());
            statement.setTimestamp(3, Timestamp.valueOf(user.createdAt()));
            statement.executeUpdate();

            try (ResultSet keys = statement.getGeneratedKeys()) {
                keys.next();
                return new User(keys.getLong(1), user.username(), user.passwordHash(), user.createdAt());
            }
        } catch (SQLException exception) {
            throw new IllegalStateException("No fue posible guardar el usuario.", exception);
        }
    }

    @Override
    public Optional<User> findByUsername(String username) {
        String sql = "SELECT * FROM users WHERE LOWER(username) = LOWER(?)";

        try (Connection connection = connectionProvider.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, username);

            try (ResultSet result = statement.executeQuery()) {
                if (!result.next()) {
                    return Optional.empty();
                }

                return Optional.of(new User(
                        result.getLong("id"),
                        result.getString("username"),
                        result.getString("password_hash"),
                        result.getTimestamp("created_at").toLocalDateTime()
                ));
            }
        } catch (SQLException exception) {
            throw new IllegalStateException("No fue posible consultar el usuario.", exception);
        }
    }
}
