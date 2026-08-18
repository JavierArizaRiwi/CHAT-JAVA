package com.riwi.chat.server.infrastructure.database;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.Statement;

public class DatabaseInitializer {
    private final ConnectionProvider connectionProvider;

    public DatabaseInitializer(ConnectionProvider connectionProvider) {
        this.connectionProvider = connectionProvider;
    }

    public void initialize() {
        try (InputStream input = getClass().getResourceAsStream("/schema.sql")) {
            if (input == null) {
                throw new IllegalStateException("No se encontró schema.sql.");
            }

            String script = new String(input.readAllBytes(), StandardCharsets.UTF_8);

            try (Connection connection = connectionProvider.getConnection();
                 Statement statement = connection.createStatement()) {
                statement.execute(script);
            }
        } catch (Exception exception) {
            throw new IllegalStateException("No fue posible inicializar la base de datos.", exception);
        }
    }
}
