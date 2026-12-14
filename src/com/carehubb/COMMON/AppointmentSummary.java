package com.carehubb.COMMON;

import com.carehubb.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;

public class AppointmentSummary extends Thread {

    private final int userId;
    private final HashMap<String, Integer> summary = new HashMap<>();

    public AppointmentSummary(int userId) {
        this.userId = userId;
    }

    @Override
    public void run() {

        String sql = "SELECT a.status, COUNT(*) AS total " +
                     "FROM appointments a " +
                     "JOIN patients p ON a.patient_id = p.patient_id " +
                     "WHERE p.user_id = ? " +
                     "GROUP BY a.status";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                System.out.println("Database connection failed!");
                return;
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, userId);

                try (ResultSet rs = ps.executeQuery()) {

                    while (rs.next()) {
                        summary.put(
                            rs.getString("status"),
                            rs.getInt("total")
                        );
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println("Summary Error: " + e.getMessage());
        }
    }

    public void displaySummary() {

        System.out.println("\n===== APPOINTMENT SUMMARY =====");

        if (summary.isEmpty()) {
            System.out.println("No appointment summary available.");
        } else {
            for (String status : summary.keySet()) {
                System.out.println(status + ": " + summary.get(status));
            }
        }
    }
}