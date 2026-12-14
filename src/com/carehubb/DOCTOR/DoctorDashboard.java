package com.carehubb.DOCTOR;

import com.carehubb.UpdateAppointmentStatus;
import java.util.Scanner;

public class DoctorDashboard {

    public static void showDashboard(Scanner sc, int userId) {

        while (true) {

            System.out.println("\n================================");
            System.out.println("         DOCTOR DASHBOARD");
            System.out.println("================================");
            System.out.println("1. View My Profile");
            System.out.println("2. View My Appointments");
            System.out.println("3. Update Appointment Status");
            System.out.println("4. Logout");

            System.out.print("Enter your choice: ");
            String choice = sc.nextLine();

            switch (choice) {

                case "1":
                    DoctorProfile.viewProfile(userId);
                    break;

                case "2":
                    DoctorAppointments.viewAppointments(userId);
                    break;

                case "3":
                    UpdateAppointmentStatus.updateStatus(sc, userId);
                    break;

                case "4":
                    System.out.println("Doctor logged out successfully!");
                    return;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}