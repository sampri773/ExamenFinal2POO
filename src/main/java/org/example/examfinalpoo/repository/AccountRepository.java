package org.example.examfinalpoo.repository;

import lombok.AllArgsConstructor;
import org.example.examfinalpoo.config.DatabaseConnection;
import org.example.examfinalpoo.model.Account;
import org.example.examfinalpoo.model.AccountType;
import org.springframework.stereotype.Repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Optional;

@Repository
@AllArgsConstructor
public class AccountRepository {

    private final DatabaseConnection databaseConnection;

    public Optional<Account> findById(String id) {
        String sql = "SELECT * FROM \"account\" WHERE id = ?";
        try (
                Connection connection = databaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)
        ) {
            statement.setString(1, id);
            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {
                Account account = new Account(
                        resultSet.getString("id"),
                        AccountType.valueOf(resultSet.getString("account_type")),
                        new ArrayList<>()
                );
                return Optional.of(account);
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return Optional.empty();
    }
}