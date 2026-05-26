package com.sangbas.rental.infrastructure;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.sangbas.rental.domain.entity.User;
import com.sangbas.rental.domain.repository.UserRepository;
import com.sangbas.rental.infrastructure.database.DatabaseConnection;
import com.sangbas.rental.infrastructure.database.MySqlDatabaseConnection;

public class UserRepositoryImpl implements UserRepository {
    private static final String SAVE_SQL = "INSERT INTO users (id, name) VALUES (?, ?)";
    private static final String FIND_SQL = "SELECT id, name FROM users WHERE id = ?";

    private final DatabaseConnection databaseConnection;

    public UserRepositoryImpl() {
        this(new MySqlDatabaseConnection());
    }

    public UserRepositoryImpl(DatabaseConnection databaseConnection) {
        this.databaseConnection = databaseConnection;
    }

    @Override
    public void save(User user) {
        try (Connection connection = databaseConnection.connect()) {
            try (PreparedStatement stmt = connection.prepareStatement(SAVE_SQL)) {
                stmt.setString(1, user.getId());
                stmt.setString(2, user.getName());
                stmt.executeUpdate();
            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to save user to PostgreSQL", e);
        }
    }

    @Override
    public User findById(String id) {
        try (Connection connection = databaseConnection.connect();
             PreparedStatement stmt = connection.prepareStatement(FIND_SQL)) {
            stmt.setString(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new User(rs.getString("id"), rs.getString("name"));
                }
                return null;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to query user from PostgreSQL", e);
        }
    }
}
