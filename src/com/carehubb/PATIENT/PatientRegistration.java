package com.carehubb.PATIENT;

import com.carehubb.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class PatientRegistration {

    public static void registerPatient(Scanner sc) {

        System.out.println("\n===== PATIENT REGISTRATION =====");

        try {
            System.out.print("Enter name: ");
            String name = sc.nextLine().trim();

            if (name.isEmpty()) {
                throw new IllegalArgumentException("Name cannot be empty.");
            }

            System.out.print("Enter email: ");
            String email = sc.nextLine().trim();

            if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
                throw new IllegalArgumentException("Invalid email address.");
            }

            System.out.print("Enter password: ");
            String password = sc.nextLine();

            if (password.length() < 6) {
                throw new IllegalArgumentException(
                    "Password must contain at least 6 characters."
                );
            }

            System.out.print("Enter age: ");
            int age = Integer.parseInt(sc.nextLine().trim());

            if (age <= 0 || age > 120) {
                throw new IllegalArgumentException("Enter a valid age.");
            }

            System.out.print("Enter gender: ");
            String gender = sc.nextLine().trim();

            if (gender.isEmpty()) {
                throw new IllegalArgumentException("Gender cannot be empty.");
            }

            System.out.print("Enter phone: ");
            String phone = sc.nextLine().trim();

            if (!phone.matches("[0-9]{10}")) {
                throw new IllegalArgumentException(
                    "Phone number must contain 10 digits."
                );
            }

            System.out.print("Enter address: ");
            String address = sc.nextLine().trim();

            if (address.isEmpty()) {
                throw new IllegalArgumentException("Address cannot be empty.");
            }

            System.out.print("Enter blood group: ");
            String bloodGroup = sc.nextLine().trim();

            if (bloodGroup.isEmpty()) {
                throw new IllegalArgumentException("Blood group cannot be empty.");
            }

            String userSQL =
                "INSERT INTO users (name, email, password_hash, role) " +
                "VALUES (?, ?, ?, ?)";

            String patientSQL =
                "INSERT INTO patients " +
                "(user_id, age, gender, phone, address, blood_group) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

            Connection con = DBConnection.getConnection();

            if (con == null) {
                System.out.println("Database connection failed!");
                return;
            }

            try (con) {

                con.setAutoCommit(false);

                try {
                    int userId;

                    try (PreparedStatement ps = con.prepareStatement(
                            userSQL, Statement.RETURN_GENERATED_KEYS)) {

                        ps.setString(1, name);
                        ps.setString(2, email);
                        ps.setString(3, password);
                        ps.setString(4, "PATIENT");

                        ps.executeUpdate();

                        try (var rs = ps.getGeneratedKeys()) {

                            if (!rs.next()) {
                                throw new SQLException(
                                    "User ID was not generated."
                                );
                            }

                            userId = rs.getInt(1);
                        }
                    }

                    try (PreparedStatement ps =
                            con.prepareStatement(patientSQL)) {

                        ps.setInt(1, userId);
                        ps.setInt(2, age);
                        ps.setString(3, gender);
                        ps.setString(4, phone);
                        ps.setString(5, address);
                        ps.setString(6, bloodGroup);

                        ps.executeUpdate();
                    }

                    con.commit();

                    System.out.println(
                        "\nPatient registered successfully!"
                    );

                } catch (SQLException e) {

                    try {
                        con.rollback();
                        System.out.println("Transaction rolled back.");
                    } catch (SQLException rollbackError) {
                        e.addSuppressed(rollbackError);
                    }

                    if (e.getErrorCode() == 1062) {
                        System.out.println(
                            "Registration failed: Email already exists."
                        );
                    } else {
                        System.out.println(
                            "Registration failed: " + e.getMessage()
                        );
                    }
                }

            } catch (SQLException e) {
                System.out.println(
                    "Database operation failed: " + e.getMessage()
                );
            }

        } catch (NumberFormatException e) {
            System.out.println("Invalid age! Please enter a number.");

        } catch (IllegalArgumentException e) {
            System.out.println("Input Error: " + e.getMessage());

        } catch (Exception e) {
            System.out.println("Unexpected Error: " + e.getMessage());
        }
    }
}
