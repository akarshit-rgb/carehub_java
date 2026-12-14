package com.carehubb.COMMON;

import java.sql.Date;
import java.sql.Time;
import java.time.format.DateTimeFormatter;

public class Appointment {

    private final int appointmentId;
    private final String doctorName;
    private final String specialty;
    private final Date appointmentDate;
    private final Time appointmentTime;
    private final String reason;
    private final String status;

    public Appointment(int appointmentId, String doctorName,
            String specialty, Date appointmentDate,
            Time appointmentTime, String reason, String status) {

        this.appointmentId = appointmentId;
        this.doctorName = doctorName;
        this.specialty = specialty;
        this.appointmentDate = appointmentDate;
        this.appointmentTime = appointmentTime;
        this.reason = reason;
        this.status = status;
    }

    public void display() {

        System.out.println("\nAppointment ID: " + appointmentId);
        System.out.println("Doctor: " + doctorName);
        System.out.println("Specialty: " + specialty);

        System.out.println("Date: " +
            appointmentDate.toLocalDate().format(
                DateTimeFormatter.ofPattern("dd-MM-yyyy")
            )
        );

        System.out.println("Time: " +
            appointmentTime.toLocalTime().format(
                DateTimeFormatter.ofPattern("hh:mm a")
            )
        );

        System.out.println("Reason: " + reason);
        System.out.println("Status: " + status);
        System.out.println("----------------------------");
    }
}