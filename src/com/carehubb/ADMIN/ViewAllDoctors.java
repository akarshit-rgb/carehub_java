package com.carehubb.ADMIN;

import com.carehubb.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ViewAllDoctors {

    public static void showDoctors() {

        String sql = "SELECT d.doctor_id, u.name, u.email, " +
                     "d.specialty, d.qualification, " +
                     "d.experience_years, d.phone, d.about " +
                     "FROM doctors d " +
                     "JOIN users u ON d.user_id = u.user_id " +
                     "ORDER BY d.doctor_id";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                System.out.println("Database connection failed!");
                return;
            }

            try (PreparedStatement ps = con.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                System.out.println("\n========== ALL DOCTORS ==========");

                boolean found = false;

                while (rs.next()) {

                    found = true;

                    System.out.println("\nDoctor ID    : " + rs.getInt("doctor_id"));
                    System.out.println("Name         : " + rs.getString("name"));
                    System.out.println("Email        : " + rs.getString("email"));
                    System.out.println("Specialty    : " + rs.getString("specialty"));
                    System.out.println("Qualification: " + rs.getString("qualification"));
                    System.out.println("Experience   : " + rs.getInt("experience_years") + " years");
                    System.out.println("Phone        : " + rs.getString("phone"));
                    System.out.println("About        : " + rs.getString("about"));

                    System.out.println("----------------------------------");
                }

                if (!found) {
                    System.out.println("No doctors found!");
                }
            }

        } catch (SQLException e) {
            System.out.println("Error fetching doctors: " + e.getMessage());
        }
    }
}