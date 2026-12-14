package com.carehubb.ADMIN;

import com.carehubb.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.format.DateTimeFormatter;

public class ManageAppointments {

    public static void showAppointments() {

        String sql =
            "SELECT a.appointment_id, pu.name AS patient_name, " +
            "du.name AS doctor_name, d.specialty, " +
            "a.appointment_date, a.appointment_time, " +
            "a.reason, a.status " +
            "FROM appointments a " +
            "JOIN patients p ON a.patient_id = p.patient_id " +
            "JOIN users pu ON p.user_id = pu.user_id " +
            "JOIN doctors d ON a.doctor_id = d.doctor_id " +
            "JOIN users du ON d.user_id = du.user_id " +
            "ORDER BY a.appointment_date DESC, a.appointment_time DESC";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                System.out.println("Database connection failed!");
                return;
            }

            try (PreparedStatement ps = con.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                System.out.println("\n========== ALL APPOINTMENTS ==========");

                boolean found = false;

                while (rs.next()) {

                    found = true;

                    System.out.println("\nAppointment ID : " +
                        rs.getInt("appointment_id"));

                    System.out.println("Patient        : " +
                        rs.getString("patient_name"));

                    System.out.println("Doctor         : " +
                        rs.getString("doctor_name"));

                    System.out.println("Specialty      : " +
                        rs.getString("specialty"));

                    System.out.println("Date           : " +
                        rs.getDate("appointment_date").toLocalDate()
                            .format(DateTimeFormatter.ofPattern("dd-MM-yyyy"))
                    );

                    System.out.println("Time           : " +
                        rs.getTime("appointment_time").toLocalTime()
                            .format(DateTimeFormatter.ofPattern("hh:mm a"))
                    );

                    System.out.println("Reason         : " +
                        rs.getString("reason"));

                    System.out.println("Status         : " +
                        rs.getString("status"));

                    System.out.println("--------------------------------------");
                }

                if (!found) {
                    System.out.println("No appointments found!");
                }
            }

        } catch (SQLException e) {
            System.out.println("Error fetching appointments: " +
                e.getMessage());
        }
    }
}