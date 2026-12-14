package com.carehubb.ADMIN;

import com.carehubb.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ViewAllUsers {

    public static void showUsers() {

        String sql = "SELECT user_id, name, email, role, created_at " +
                     "FROM users ORDER BY user_id";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                System.out.println("Database connection failed!");
                return;
            }

            try (PreparedStatement ps = con.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                System.out.println("\n========== ALL USERS ==========");

                boolean found = false;

                while (rs.next()) {

                    found = true;

                    System.out.println("\nUser ID    : " + rs.getInt("user_id"));
                    System.out.println("Name       : " + rs.getString("name"));
                    System.out.println("Email      : " + rs.getString("email"));
                    System.out.println("Role       : " + rs.getString("role"));
                    System.out.println("Created At : " + rs.getTimestamp("created_at"));

                    System.out.println("--------------------------------");
                }

                if (!found) {
                    System.out.println("No users found!");
                }
            }

        } catch (SQLException e) {
            System.out.println("Error fetching users: " + e.getMessage());
        }
    }
}