package com.sangbas.rental.infrastructure.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import com.sangbas.rental.util.Config;

public class MySqlDatabaseConnection implements DatabaseConnection {
    private final String url;
    private final String username;
    private final String password;

    public MySqlDatabaseConnection() {
        String host = Config.get("db.host", "localhost");
        String port = Config.get("db.port", "3306");
        String database = Config.get("db.database", "rentaldb");
        this.username = Config.get("db.username", "root");
        this.password = Config.get("db.password", "");
        this.url = String.format("jdbc:mysql://%s:%s/%s?useSSL=false&allowPublicKeyRetrieval=true", host, port, database);
    }

    public MySqlDatabaseConnection(String url, String username, String password) {
        this.url = url;
        this.username = username;
        this.password = password;
    }

    @Override
    public Connection connect() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("MySQL JDBC driver not found on classpath", e);
        }
        return DriverManager.getConnection(url, username, password);
    }
}
