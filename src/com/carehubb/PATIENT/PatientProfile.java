package com.carehubb.PATIENT;

import com.carehubb.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class PatientProfile {

    public static void viewProfile(int userId) {

        String sql = "SELECT u.name, u.email, p.age, p.gender, " +
                     "p.phone, p.address, p.blood_group " +
                     "FROM users u " +
                     "JOIN patients p ON u.user_id = p.user_id " +
                     "WHERE u.user_id = ?";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                System.out.println("Database connection failed!");
                return;
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, userId);

                try (ResultSet rs = ps.executeQuery()) {

                    if (rs.next()) {

                        System.out.println("\n===== MY PROFILE =====");
                        System.out.println("Name: " + rs.getString("name"));
                        System.out.println("Email: " + rs.getString("email"));
                        System.out.println("Age: " + rs.getInt("age"));
                        System.out.println("Gender: " + rs.getString("gender"));
                        System.out.println("Phone: " + rs.getString("phone"));
                        System.out.println("Address: " + rs.getString("address"));
                        System.out.println("Blood Group: " + rs.getString("blood_group"));

                    } else {
                        System.out.println("Patient profile not found!");
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println("Profile Error: " + e.getMessage());
        }
    }
}