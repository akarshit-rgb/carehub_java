package com.carehubb.DOCTOR;

import com.carehubb.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.format.DateTimeFormatter;

public class DoctorAppointments {

    public static void viewAppointments(int userId) {

        String sql = "SELECT a.appointment_id, u.name AS patient_name, " +
                     "a.appointment_date, a.appointment_time, " +
                     "a.reason, a.status " +
                     "FROM appointments a " +
                     "JOIN doctors d ON a.doctor_id = d.doctor_id " +
                     "JOIN patients p ON a.patient_id = p.patient_id " +
                     "JOIN users u ON p.user_id = u.user_id " +
                     "WHERE d.user_id = ? " +
                     "ORDER BY a.appointment_date, a.appointment_time";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                System.out.println("Database connection failed!");
                return;
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, userId);

                try (ResultSet rs = ps.executeQuery()) {

                    System.out.println("\n===== MY APPOINTMENTS =====");

                    boolean found = false;

                    while (rs.next()) {

                        found = true;

                        System.out.println("\nAppointment ID: " +
                                rs.getInt("appointment_id"));

                        System.out.println("Patient Name: " +
                                rs.getString("patient_name"));

                        System.out.println("Date: " +
                            rs.getDate("appointment_date").toLocalDate()
                                .format(DateTimeFormatter.ofPattern("dd-MM-yyyy"))
                        );

                        System.out.println("Time: " +
                            rs.getTime("appointment_time").toLocalTime()
                                .format(DateTimeFormatter.ofPattern("hh:mm a"))
                        );

                        System.out.println("Reason: " +
                                rs.getString("reason"));

                        System.out.println("Status: " +
                                rs.getString("status"));

                        System.out.println("----------------------------");
                    }

                    if (!found) {
                        System.out.println("No appointments found.");
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println("Appointment Error: " + e.getMessage());
        }
    }
}