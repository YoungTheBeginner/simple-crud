package com.example.simplecrud;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class Database {
    private static final Path DATA_DIR = Path.of("data");
    private static final Path DATABASE_PATH = DATA_DIR.resolve("simplecrud.db");
    private static final String JDBC_URL = "jdbc:sqlite:" + DATABASE_PATH.toAbsolutePath();

    static {
        try {
            Class.forName("org.sqlite.JDBC");
        } catch (ClassNotFoundException exception) {
            throw new ExceptionInInitializerError(exception);
        }
    }

    private Database() {
    }

    public static Connection getConnection() throws SQLException {
        try {
            Files.createDirectories(DATA_DIR);
        } catch (IOException exception) {
            throw new SQLException("Failed to create data directory", exception);
        }

        return DriverManager.getConnection(JDBC_URL);
    }
}
