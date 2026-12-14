
package com.carehubb.PATIENT;

import com.carehubb.DBConnection;
import com.carehubb.DOCTOR.AvailableDoctors;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Time;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.Locale;
import java.util.Scanner;

public class BookAppointment {

    public static void book(Scanner sc, int userId) {

        System.out.println("\n===== BOOK APPOINTMENT =====");

        int patientId;

        String patientSql =
            "SELECT patient_id FROM patients WHERE user_id = ?";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                System.out.println("Database connection failed!");
                return;
            }

            try (PreparedStatement ps =
                    con.prepareStatement(patientSql)) {

                ps.setInt(1, userId);

                try (ResultSet rs = ps.executeQuery()) {

                    if (!rs.next()) {
                        System.out.println("Patient profile not found!");
                        return;
                    }

                    patientId = rs.getInt("patient_id");
                }
            }

        } catch (SQLException e) {
            System.out.println("Patient error: " + e.getMessage());
            return;
        }

        try {

            AvailableDoctors.viewDoctors();

            System.out.print("\nEnter Doctor ID: ");
            int doctorId = Integer.parseInt(sc.nextLine().trim());

            if (doctorId <= 0) {
                System.out.println("Invalid Doctor ID!");
                return;
            }

            System.out.print("Enter date (DD-MM-YYYY): ");
            String dateInput = sc.nextLine().trim();

            DateTimeFormatter dateFormatter =
                DateTimeFormatter.ofPattern("dd-MM-uuuu", Locale.ENGLISH)
                    .withResolverStyle(ResolverStyle.STRICT);

            LocalDate date =
                LocalDate.parse(dateInput, dateFormatter);

            System.out.print("Enter time (HH:MM AM/PM): ");
            String timeInput =
                sc.nextLine().trim().toUpperCase(Locale.ENGLISH);

            String[] timeParts = timeInput.split("\\s+");

            if (timeParts.length != 2) {
                System.out.println("Invalid time! Use HH:MM AM/PM.");
                return;
            }

            String[] clockParts = timeParts[0].split(":");

            if (clockParts.length != 2) {
                System.out.println("Invalid time format!");
                return;
            }

            int hour = Integer.parseInt(clockParts[0]);
            int minute = Integer.parseInt(clockParts[1]);

            String period = timeParts[1];

            if (hour < 1 || hour > 12 ||
                minute < 0 || minute > 59 ||
                (!period.equals("AM") && !period.equals("PM"))) {

                System.out.println("Invalid time! Use HH:MM AM/PM.");
                return;
            }

            if (period.equals("AM") && hour == 12) {
                hour = 0;
            } else if (period.equals("PM") && hour != 12) {
                hour += 12;
            }

            LocalTime time = LocalTime.of(hour, minute);

            System.out.print("Enter reason: ");
            String reason = sc.nextLine().trim();

            if (reason.isEmpty()) {
                System.out.println("Reason cannot be empty!");
                return;
            }

            String sql = "{CALL book_appointment(?, ?, ?, ?, ?)}";

            try (Connection con = DBConnection.getConnection()) {

                if (con == null) {
                    System.out.println("Database connection failed!");
                    return;
                }

                try (CallableStatement cs = con.prepareCall(sql)) {

                    cs.setInt(1, patientId);
                    cs.setInt(2, doctorId);
                    cs.setDate(3, Date.valueOf(date));
                    cs.setTime(4, Time.valueOf(time));
                    cs.setString(5, reason);

                    boolean hasResult = cs.execute();

                    if (hasResult) {

                        try (ResultSet rs = cs.getResultSet()) {

                            if (rs.next()) {

                                System.out.println("\n" +
                                    rs.getString("message"));

                                System.out.println("Appointment ID: " +
                                    rs.getInt("appointment_id"));
                            }
                        }
                    }
                }
            }

        } catch (DateTimeParseException e) {

            System.out.println("Invalid date! Use DD-MM-YYYY.");

        } catch (NumberFormatException e) {

            System.out.println("Please enter valid numeric values!");

        } catch (SQLException e) {

            System.out.println(
                "Appointment booking failed: " + e.getMessage()
            );
        }
    }
}
