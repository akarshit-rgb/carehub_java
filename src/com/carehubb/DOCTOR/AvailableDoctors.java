package com.carehubb.DOCTOR;

import com.carehubb.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AvailableDoctors {

    public static void viewDoctors() {

        String sql = "SELECT d.doctor_id, u.name, d.specialty, " +
                     "d.qualification, d.experience_years, d.phone " +
                     "FROM users u " +
                     "JOIN doctors d ON u.user_id = d.user_id " +
                     "WHERE u.role = 'DOCTOR'";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                System.out.println("Database connection failed!");
                return;
            }

            try (PreparedStatement ps = con.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                System.out.println("\n===== AVAILABLE DOCTORS =====");

                boolean found = false;

                while (rs.next()) {

                    found = true;

                    System.out.println("\nDoctor ID: " + rs.getInt("doctor_id"));
                    System.out.println("Name: " + rs.getString("name"));
                    System.out.println("Specialty: " + rs.getString("specialty"));
                    System.out.println("Qualification: " + rs.getString("qualification"));
                    System.out.println("Experience: " + rs.getInt("experience_years") + " years");
                    System.out.println("Phone: " + rs.getString("phone"));
                    System.out.println("----------------------------");
                }

                if (!found) {
                    System.out.println("No doctors available.");
                }
            }

        } catch (SQLException e) {
            System.out.println("Doctor Error: " + e.getMessage());
        }
    }
}