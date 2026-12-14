package com.carehubb.ADMIN;

import com.carehubb.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ViewAllPatients {

    public static void showPatients() {

        String sql = "SELECT p.patient_id, u.name, u.email, " +
                     "p.age, p.gender, p.phone, p.address, p.blood_group " +
                     "FROM patients p " +
                     "JOIN users u ON p.user_id = u.user_id " +
                     "ORDER BY p.patient_id";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                System.out.println("Database connection failed!");
                return;
            }

            try (PreparedStatement ps = con.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                System.out.println("\n========== ALL PATIENTS ==========");

                boolean found = false;

                while (rs.next()) {

                    found = true;

                    System.out.println("\nPatient ID : " + rs.getInt("patient_id"));
                    System.out.println("Name       : " + rs.getString("name"));
                    System.out.println("Email      : " + rs.getString("email"));
                    System.out.println("Age        : " + rs.getInt("age"));
                    System.out.println("Gender     : " + rs.getString("gender"));
                    System.out.println("Phone      : " + rs.getString("phone"));
                    System.out.println("Address    : " + rs.getString("address"));
                    System.out.println("Blood Group: " + rs.getString("blood_group"));
                    System.out.println("----------------------------------");
                }

                if (!found) {
                    System.out.println("No patients found!");
                }
            }

        } catch (SQLException e) {
            System.out.println("Error fetching patients: " + e.getMessage());
        }
    }
}