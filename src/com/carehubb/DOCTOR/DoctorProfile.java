package com.carehubb.DOCTOR;

import com.carehubb.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DoctorProfile {

    public static void viewProfile(int userId) {

        String sql = "SELECT u.name, u.email, d.specialty, " +
                     "d.qualification, d.experience_years, " +
                     "d.phone, d.about " +
                     "FROM users u " +
                     "JOIN doctors d ON u.user_id = d.user_id " +
                     "WHERE u.user_id = ? AND u.role = 'DOCTOR'";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                System.out.println("Database connection failed!");
                return;
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, userId);

                try (ResultSet rs = ps.executeQuery()) {

                    System.out.println("\n===== DOCTOR PROFILE =====");

                    if (rs.next()) {

                        System.out.println("Name: " +
                                rs.getString("name"));

                        System.out.println("Email: " +
                                rs.getString("email"));

                        System.out.println("Specialty: " +
                                rs.getString("specialty"));

                        System.out.println("Qualification: " +
                                rs.getString("qualification"));

                        System.out.println("Experience: " +
                                rs.getInt("experience_years") + " years");

                        System.out.println("Phone: " +
                                rs.getString("phone"));

                        System.out.println("About: " +
                                rs.getString("about"));

                    } else {
                        System.out.println("Doctor profile not found!");
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println("Profile Error: " + e.getMessage());
        }
    }
}