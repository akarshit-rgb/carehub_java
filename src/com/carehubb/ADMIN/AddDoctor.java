package com.carehubb.ADMIN;

import com.carehubb.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class AddDoctor {

    public static void addDoctor(Scanner sc) {

        System.out.println("\n========== ADD NEW DOCTOR ==========");

        System.out.print("Enter doctor name: ");
        String name = sc.nextLine().trim();

        System.out.print("Enter email: ");
        String email = sc.nextLine().trim();

        System.out.print("Enter password: ");
        String password = sc.nextLine();

        System.out.print("Enter specialty: ");
        String specialty = sc.nextLine().trim();

        System.out.print("Enter qualification: ");
        String qualification = sc.nextLine().trim();

        System.out.print("Enter experience in years: ");

        int experience;

        try {
            experience = Integer.parseInt(sc.nextLine());

            if (experience < 0) {
                System.out.println("Experience cannot be negative!");
                return;
            }

        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid experience!");
            return;
        }

        System.out.print("Enter phone number: ");
        String phone = sc.nextLine().trim();

        System.out.print("Enter about doctor: ");
        String about = sc.nextLine().trim();

        if (name.isEmpty() || email.isEmpty() || password.isEmpty()
                || specialty.isEmpty() || qualification.isEmpty()
                || phone.isEmpty() || about.isEmpty()) {

            System.out.println("All fields are required!");
            return;
        }

        if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            System.out.println("Invalid email address!");
            return;
        }

        if (!phone.matches("[0-9]{10}")) {
            System.out.println("Phone number must contain 10 digits!");
            return;
        }

        if (password.length() < 6) {
            System.out.println("Password must contain at least 6 characters!");
            return;
        }

        String userSql =
            "INSERT INTO users (name, email, password_hash, role) " +
            "VALUES (?, ?, ?, 'DOCTOR')";

        String doctorSql =
            "INSERT INTO doctors (user_id, specialty, qualification, " +
            "experience_years, phone, about) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                System.out.println("Database connection failed!");
                return;
            }

            con.setAutoCommit(false);

            try {
                int userId;

                try (PreparedStatement ps = con.prepareStatement(
                        userSql, PreparedStatement.RETURN_GENERATED_KEYS)) {

                    ps.setString(1, name);
                    ps.setString(2, email);
                    ps.setString(3, password);

                    ps.executeUpdate();

                    try (ResultSet rs = ps.getGeneratedKeys()) {

                        if (!rs.next()) {
                            throw new SQLException("User ID not generated!");
                        }

                        userId = rs.getInt(1);
                    }
                }

                try (PreparedStatement ps = con.prepareStatement(doctorSql)) {

                    ps.setInt(1, userId);
                    ps.setString(2, specialty);
                    ps.setString(3, qualification);
                    ps.setInt(4, experience);
                    ps.setString(5, phone);
                    ps.setString(6, about);

                    ps.executeUpdate();
                }

                con.commit();

                System.out.println("\nDoctor added successfully!");
                System.out.println("Doctor User ID: " + userId);

            } catch (SQLException e) {

                con.rollback();

                if (e.getErrorCode() == 1062) {
                    System.out.println("Email already exists!");
                } else {
                    System.out.println("Unable to add doctor: " + e.getMessage());
                }

            } finally {
                con.setAutoCommit(true);
            }

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }
}