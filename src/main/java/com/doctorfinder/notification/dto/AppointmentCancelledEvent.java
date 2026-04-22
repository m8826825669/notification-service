package com.doctorfinder.notification.dto;

import lombok.Data;

/** appointment.cancelled → cancellation email to patient */
@Data
public class AppointmentCancelledEvent {
    private Long appointmentId;
    private Long userId;
    private Long doctorId;
    private String patientEmail;
    private String patientName;
    private String doctorName;
    private String appointmentDate;
    private String appointmentTime;
    private String cancelledBy;   // PATIENT or DOCTOR
    private String reason;
}
