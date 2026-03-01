package qlns.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Database {
    private static final String URL_SERVER = "jdbc:mysql://localhost:3307/";
    private static final String DB_NAME = "qlns_db";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    public static Connection ketNoi() {
        Connection conn = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Connect to server and create database if not exists
            try (Connection serverConn = DriverManager.getConnection(URL_SERVER, USER, PASSWORD);
                    Statement stmt = serverConn.createStatement()) {
                stmt.executeUpdate("CREATE DATABASE IF NOT EXISTS " + DB_NAME
                        + " CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci");
            } catch (SQLException e) {
                // Ignore if already created or no permission
                System.out.println("Tạo database: " + e.getMessage());
            }

            conn = DriverManager.getConnection(URL_SERVER + DB_NAME + "?useUnicode=true&characterEncoding=UTF-8", USER,
                    PASSWORD);
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
        return conn;
    }
}
