package org.example.examfinalpoo.config;


import org.springframework.stereotype.Component;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

@Component
public class DatabaseConnection {
    public Connection getConnection(){
        try {
            var connection = DriverManager.getConnection(
                    "jdbc:postgresql://localhost:5432/banque",
                    "postgres",
                    "290519");
            return connection;
        } catch (SQLException e) {
            System.out.println("SQL Error : " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }   ;
}
