package com.carehubb.DOCTOR;

import com.carehubb.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Time;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class DoctorAvailability {

    public static void manageAvailability(Scanner sc, int userId) {

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                System.out.println("Database connection failed!");
                return;
            }

            String doctorSql =
                "SELECT doctor_id FROM doctors WHERE user_id = ?";

            int doctorId;

            try (PreparedStatement ps = con.prepareStatement(doctorSql)) {

                ps.setInt(1, userId);

                try (ResultSet rs = ps.executeQuery()) {

                    if (!rs.next()) {
                        System.out.println("Doctor not found!");
                        return;
                    }

                    doctorId = rs.getInt("doctor_id");
                }
            }

            System.out.println("\n===== MANAGE AVAILABILITY =====");
            System.out.println("1. Add Availability");
            System.out.println("2. View My Availability");

            System.out.print("Enter choice: ");
            String choice = sc.nextLine();

            if (choice.equals("1")) {

                System.out.print("Enter day (MONDAY-SUNDAY): ");
                String day = sc.nextLine().trim().toUpperCase();

                if (!day.matches(
                    "MONDAY|TUESDAY|WEDNESDAY|THURSDAY|FRIDAY|SATURDAY|SUNDAY")) {
                    System.out.println("Invalid day!");
                    return;
                }

                System.out.print("Enter start time (HH:MM): ");
                LocalTime startTime = LocalTime.parse(sc.nextLine());

                System.out.print("Enter end time (HH:MM): ");
                LocalTime endTime = LocalTime.parse(sc.nextLine());

                if (!endTime.isAfter(startTime)) {
                    System.out.println("End time must be later than start time!");
                    return;
                }

                String sql =
                    "INSERT INTO doctor_availability " +
                    "(doctor_id, available_day, start_time, end_time) " +
                    "VALUES (?, ?, ?, ?)";

                try (PreparedStatement ps = con.prepareStatement(sql)) {

                    ps.setInt(1, doctorId);
                    ps.setString(2, day);
                    ps.setTime(3, Time.valueOf(startTime));
                    ps.setTime(4, Time.valueOf(endTime));

                    ps.executeUpdate();

                    System.out.println("Availability added successfully!");
                }

            } else if (choice.equals("2")) {

                String sql =
                    "SELECT * FROM doctor_availability " +
                    "WHERE doctor_id = ?";

                try (PreparedStatement ps = con.prepareStatement(sql)) {

                    ps.setInt(1, doctorId);

                    try (ResultSet rs = ps.executeQuery()) {

                        System.out.println("\n===== MY AVAILABILITY =====");

                        boolean found = false;

                        while (rs.next()) {

                            found = true;

                            System.out.println(
                                "Day: " + rs.getString("available_day"));

                            System.out.println(
                                "Start: " + rs.getTime("start_time"));

                            System.out.println(
                                "End: " + rs.getTime("end_time"));

                            System.out.println("----------------------");
                        }

                        if (!found) {
                            System.out.println("No availability added yet.");
                        }
                    }
                }

            } else {
                System.out.println("Invalid choice!");
            }

        } catch (DateTimeParseException e) {
            System.out.println("Invalid time! Use HH:MM format.");

        } catch (SQLException e) {
            System.out.println("Availability Error: " + e.getMessage());
        }
    }
}