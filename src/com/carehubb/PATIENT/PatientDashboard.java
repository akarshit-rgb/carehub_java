package com.carehubb.PATIENT;

import com.carehubb.DOCTOR.AvailableDoctors;
import com.carehubb.ViewAppointments;
import java.util.Scanner;

public class PatientDashboard {

    public static void showDashboard(Scanner sc, int userId) {

        while (true) {

            System.out.println("\n================================");
            System.out.println("        PATIENT DASHBOARD");
            System.out.println("================================");
            System.out.println("1. View My Profile");
            System.out.println("2. View Available Doctors");
            System.out.println("3. Book Appointment");
            System.out.println("4. View My Appointments");
            System.out.println("5. Cancel Appointment");
            System.out.println("6. Logout");

            System.out.print("Enter your choice: ");
            String choice = sc.nextLine();

            switch (choice) {

                case "1":
                    PatientProfile.viewProfile(userId);
                    break;

                case "2":
                    AvailableDoctors.viewDoctors();
                    break;

                case "3":
                    BookAppointment.book(sc, userId);
                    break;

                case "4":
                    ViewAppointments.view(userId);
                    break;

                case "5":
                    CancelAppointment.cancel(sc, userId);
                    break;

                case "6":
                    System.out.println("Logged out successfully!");
                    return;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}