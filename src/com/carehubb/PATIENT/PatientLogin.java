
package com.carehubb.PATIENT;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

import com.carehubb.DBConnection;

public class PatientLogin {

    public static void loginPatient(Scanner sc) {

        System.out.println("\n===== PATIENT LOGIN =====");

        System.out.print("Enter email: ");
        String email = sc.nextLine();

        System.out.print("Enter password: ");
        String password = sc.nextLine();

        String sql = "SELECT user_id, name FROM users "
                   + "WHERE email = ? AND password_hash = ? "
                   + "AND role = 'PATIENT'";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                System.out.println("Database connection failed!");
                return;
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, email);
                ps.setString(2, password);

                try (ResultSet rs = ps.executeQuery()) {

                    if (rs.next()) {
                        System.out.println("\nLogin Successful!");
                        System.out.println("Welcome, " + rs.getString("name") + "!");
                        System.out.println("User ID: " + rs.getInt("user_id"));
                    } else {
                        System.out.println("\nInvalid email or password!");
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println("Login Error: " + e.getMessage());
        }
    }
}
