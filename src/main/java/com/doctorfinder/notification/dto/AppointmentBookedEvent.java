package com.doctorfinder.notification.dto;

import lombok.Data;

/** appointment.booked → booking confirmation email to patient */
@Data
public class AppointmentBookedEvent {
    private Long appointmentId;
    private Long userId;
    private Long doctorId;
    private String patientEmail;
    private String patientName;
    private String doctorName;
    private String doctorSpecialization;
    private String clinicName;
    private String appointmentDate;
    private String appointmentTime;
    private Double consultationFee;
}
