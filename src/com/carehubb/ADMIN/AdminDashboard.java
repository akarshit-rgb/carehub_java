package com.carehubb.ADMIN;

import java.util.Scanner;

public class AdminDashboard {

    public static void showDashboard(Scanner sc, int userId) {

        int choice = 0;

        do {
            System.out.println("\n========== ADMIN DASHBOARD ==========");
            System.out.println("1. View All Patients");
            System.out.println("2. View All Doctors");
            System.out.println("3. Add New Doctor");
            System.out.println("4. View All Appointments");
            System.out.println("5. View All Users");
            System.out.println("6. Logout");
            System.out.println("=====================================");

            System.out.print("Enter your choice: ");

            if (!sc.hasNextInt()) {
                System.out.println("Please enter a valid number!");
                sc.nextLine();
                continue;
            }

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    ViewAllPatients.showPatients();
                    break;

                case 2:
                    ViewAllDoctors.showDoctors();
                    break;

                case 3:
                    AddDoctor.addDoctor(sc);
                    break;

                case 4:
                    ManageAppointments.showAppointments();
                    break;

                case 5:
                    ViewAllUsers.showUsers();
                    break;

                case 6:
                    System.out.println("Admin logged out successfully!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 6);
    }
}