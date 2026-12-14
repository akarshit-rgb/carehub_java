package com.carehubb;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL =
            "jdbc:mysql://localhost:3306/carehubb";

    private static final String USER = "root";

    private static final String PASSWORD =
            System.getenv("DB_PASSWORD");

    public static Connection getConnection() {

        if (PASSWORD == null || PASSWORD.isEmpty()) {
            System.out.println("Database password not configured!");
            return null;
        }

        try {
            Connection con = DriverManager.getConnection(
                    URL, USER, PASSWORD
            );

            return con;

        } catch (SQLException e) {
            System.out.println("Database Connection Failed!");
            System.out.println(e.getMessage());
            return null;
        }
    }
}