package com.carehubb;

import com.carehubb.DOCTOR.DoctorAppointments;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class UpdateAppointmentStatus {

    public static void updateStatus(Scanner sc, int userId) {

        System.out.println("\n===== UPDATE APPOINTMENT STATUS =====");

        DoctorAppointments.viewAppointments(userId);

        try {

            System.out.print("\nEnter Appointment ID: ");
            int appointmentId = Integer.parseInt(sc.nextLine());

            if (appointmentId <= 0) {
                System.out.println("Invalid Appointment ID!");
                return;
            }

            System.out.println("\n1. CONFIRMED");
            System.out.println("2. REJECTED");
            System.out.println("3. COMPLETED");

            System.out.print("Select new status: ");
            String choice = sc.nextLine();

            String status;

            switch (choice) {
                case "1":
                    status = "CONFIRMED";
                    break;

                case "2":
                    status = "REJECTED";
                    break;

                case "3":
                    status = "COMPLETED";
                    break;

                default:
                    System.out.println("Invalid choice!");
                    return;
            }

            String sql = "UPDATE appointments a " +
                         "JOIN doctors d ON a.doctor_id = d.doctor_id " +
                         "SET a.status = ? " +
                         "WHERE a.appointment_id = ? " +
                         "AND d.user_id = ? " +
                         "AND ((a.status = 'PENDING' " +
                         "AND ? IN ('CONFIRMED', 'REJECTED')) " +
                         "OR (a.status = 'CONFIRMED' " +
                         "AND ? = 'COMPLETED'))";

            try (Connection con = DBConnection.getConnection()) {

                if (con == null) {
                    System.out.println("Database connection failed!");
                    return;
                }

                try (PreparedStatement ps = con.prepareStatement(sql)) {

                    ps.setString(1, status);
                    ps.setInt(2, appointmentId);
                    ps.setInt(3, userId);
                    ps.setString(4, status);
                    ps.setString(5, status);

                    int result = ps.executeUpdate();

                    if (result > 0) {
                        System.out.println(
                            "\nAppointment status updated successfully!"
                        );
                        System.out.println("New Status: " + status);
                    } else {
                        System.out.println(
                            "\nAppointment not found or invalid status transition!"
                        );
                    }
                }
            }

        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid numeric Appointment ID!");

        } catch (SQLException e) {
            System.out.println("Update Error: " + e.getMessage());
        }
    }
}