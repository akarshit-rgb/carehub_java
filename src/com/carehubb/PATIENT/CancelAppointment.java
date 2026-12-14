package com.carehubb.PATIENT;

import com.carehubb.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class CancelAppointment {

    public static void cancel(Scanner sc, int userId) {

        System.out.println("\n===== CANCEL APPOINTMENT =====");

        try {

            System.out.print("Enter Appointment ID: ");
            int appointmentId = Integer.parseInt(sc.nextLine());

            if (appointmentId <= 0) {
                System.out.println("Invalid Appointment ID!");
                return;
            }

            String sql = "UPDATE appointments a " +
                         "JOIN patients p ON a.patient_id = p.patient_id " +
                         "SET a.status = 'CANCELLED' " +
                         "WHERE a.appointment_id = ? " +
                         "AND p.user_id = ? " +
                         "AND a.status = 'PENDING'";

            try (Connection con = DBConnection.getConnection()) {

                if (con == null) {
                    System.out.println("Database connection failed!");
                    return;
                }

                try (PreparedStatement ps = con.prepareStatement(sql)) {

                    ps.setInt(1, appointmentId);
                    ps.setInt(2, userId);

                    int result = ps.executeUpdate();

                    if (result > 0) {
                        System.out.println("Appointment cancelled successfully!");
                    } else {
                        System.out.println(
                            "Appointment not found or cannot be cancelled."
                        );
                    }
                }
            }

        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid numeric Appointment ID!");

        } catch (SQLException e) {
            System.out.println("Cancellation Error: " + e.getMessage());
        }
    }
}