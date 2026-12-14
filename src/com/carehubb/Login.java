package com.carehubb;

import com.carehubb.ADMIN.AdminDashboard;
import com.carehubb.DOCTOR.DoctorDashboard;
import com.carehubb.PATIENT.PatientDashboard;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Login {

    public static void loginPatient(Scanner sc) {

        System.out.println("\n===== CAREHUB LOGIN =====");

        System.out.print("Enter email: ");
        String email = sc.nextLine().trim();

        System.out.print("Enter password: ");
        String password = sc.nextLine();

        if (email.isEmpty() || password.isEmpty()) {
            System.out.println("Email and password cannot be empty!");
            return;
        }

        String sql = "SELECT user_id, name, role FROM users "
                   + "WHERE email = ? AND password_hash = ?";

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

                        int userId = rs.getInt("user_id");
                        String name = rs.getString("name");
                        String role = rs.getString("role");

                        System.out.println("\nLogin Successful!");
                        System.out.println("Welcome, " + name);
                        System.out.println("Your User ID: " + userId);
                        System.out.println("Role: " + role);

                        if ("PATIENT".equalsIgnoreCase(role)) {

                            PatientDashboard.showDashboard(sc, userId);

                        } else if ("DOCTOR".equalsIgnoreCase(role)) {

                            DoctorDashboard.showDashboard(sc, userId);

                        } else if ("ADMIN".equalsIgnoreCase(role)) {

                            AdminDashboard.showDashboard(sc, userId);

                        } else {

                            System.out.println("Invalid user role!");
                        }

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