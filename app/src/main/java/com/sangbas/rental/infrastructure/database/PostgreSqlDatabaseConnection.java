package com.sangbas.rental.infrastructure.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import com.sangbas.rental.util.Config;

public class PostgreSqlDatabaseConnection implements DatabaseConnection {
    private final String url;
    private final String username;
    private final String password;

    public PostgreSqlDatabaseConnection() {
        String host = Config.get("db.host", "localhost");
        String port = Config.get("db.port", "5432");
        String database = Config.get("db.database", "rentaldb");
        this.username = Config.get("db.username", "postgres");
        this.password = Config.get("db.password", "");
        this.url = String.format("jdbc:postgresql://%s:%s/%s", host, port, database);
    }

    public PostgreSqlDatabaseConnection(String url, String username, String password) {
        this.url = url;
        this.username = username;
        this.password = password;
    }

    @Override
    public Connection connect() throws SQLException {
        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("PostgreSQL JDBC driver not found on classpath", e);
        }
        return DriverManager.getConnection(url, username, password);
    }
}
