package com.carehubb;

import com.carehubb.PATIENT.PatientRegistration;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n================================");
            System.out.println("             CAREHUB");
            System.out.println("    Healthcare Management System");
            System.out.println("================================");
            System.out.println("1. Patient Registration");
            System.out.println("2. Login");
            System.out.println("3. Exit");

            System.out.print("Enter your choice: ");

            String choice = sc.nextLine();

            switch (choice) {

                case "1":
                    PatientRegistration.registerPatient(sc);
                    break;

                case "2":
                    Login.loginPatient(sc);
                    break;

                case "3":
                    System.out.println("Thank you for using CareHub!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}