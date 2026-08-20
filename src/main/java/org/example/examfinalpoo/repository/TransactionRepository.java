package org.example.examfinalpoo.repository;


import lombok.AllArgsConstructor;
import org.example.examfinalpoo.config.DatabaseConnection;
import org.example.examfinalpoo.model.Transaction;
import org.example.examfinalpoo.model.TransactionType;
import org.springframework.stereotype.Repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@Repository
@AllArgsConstructor
public class TransactionRepository {

    private final DatabaseConnection databaseConnection;

    public List<Transaction> findAll() {
        List<Transaction> transactions = new ArrayList<>();
        String sql = "SELECT * FROM \"transaction\"";

        try (
                Connection connection = databaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)
        ) {
            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {
                transactions.add(new Transaction(
                        resultSet.getString("id"),
                        resultSet.getTimestamp("created_at").toInstant(),
                        TransactionType.valueOf(resultSet.getString("transaction_type")),
                        resultSet.getBigDecimal("amount"),
                        resultSet.getString("reason")
                ));
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return transactions;
    }

    public List<Transaction> findByAccountId(String accountId) {
        List<Transaction> transactions = new ArrayList<>();
        String sql = "SELECT * FROM \"transaction\" WHERE account_id = ?";

        try (
                Connection connection = databaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)
        ) {
            statement.setString(1, accountId);
            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {
                transactions.add(new Transaction(
                        resultSet.getString("id"),
                        resultSet.getTimestamp("created_at").toInstant(),
                        TransactionType.valueOf(resultSet.getString("transaction_type")),
                        resultSet.getBigDecimal("amount"),
                        resultSet.getString("reason")
                ));
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return transactions;
    }

    public Transaction save(String accountId, Transaction transaction) {
        String sql = "INSERT INTO \"transaction\" (id, account_id, created_at, transaction_type, amount, reason) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        try (
                Connection connection = databaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)
        ) {
            statement.setString(1, transaction.getId());
            statement.setString(2, accountId);
            statement.setTimestamp(3, java.sql.Timestamp.from(transaction.getCreatedAt()));
            statement.setString(4, transaction.getTransactionType().name());
            statement.setBigDecimal(5, transaction.getAmount());
            statement.setString(6, transaction.getReason());
            statement.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return transaction;
    }

}
