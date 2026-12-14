package com.carehubb;

import com.carehubb.COMMON.Appointment;
import com.carehubb.COMMON.AppointmentSummary;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ViewAppointments {

    public static void view(int userId) {

        AppointmentSummary summaryThread = new AppointmentSummary(userId);
        summaryThread.start();

        String sql = "SELECT a.appointment_id, u.name AS doctor_name, " +
                     "d.specialty, a.appointment_date, a.appointment_time, " +
                     "a.reason, a.status " +
                     "FROM appointments a " +
                     "JOIN doctors d ON a.doctor_id = d.doctor_id " +
                     "JOIN users u ON d.user_id = u.user_id " +
                     "JOIN patients p ON a.patient_id = p.patient_id " +
                     "WHERE p.user_id = ?";

        ArrayList<Appointment> appointments = new ArrayList<>();

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                System.out.println("Database connection failed!");
                return;
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, userId);

                try (ResultSet rs = ps.executeQuery()) {

                    while (rs.next()) {

                        Appointment appointment = new Appointment(
                            rs.getInt("appointment_id"),
                            rs.getString("doctor_name"),
                            rs.getString("specialty"),
                            rs.getDate("appointment_date"),
                            rs.getTime("appointment_time"),
                            rs.getString("reason"),
                            rs.getString("status")
                        );

                        appointments.add(appointment);
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println("Appointment Error: " + e.getMessage());
        }

        System.out.println("\n===== MY APPOINTMENTS =====");

        if (appointments.isEmpty()) {
            System.out.println("No appointments found.");
        } else {
            for (Appointment appointment : appointments) {
                appointment.display();
            }
        }

        try {
            summaryThread.join();
            summaryThread.displaySummary();

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Thread interrupted.");
        }
    }
}