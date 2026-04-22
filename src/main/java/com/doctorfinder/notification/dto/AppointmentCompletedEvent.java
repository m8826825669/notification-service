package com.doctorfinder.notification.dto;

import lombok.Data;

/** appointment.completed → review request email to patient */
@Data
public class AppointmentCompletedEvent {
    private Long appointmentId;
    private Long userId;
    private Long doctorId;
    private String patientEmail;
    private String patientName;
    private String doctorName;
    private String doctorSpecialization;
    private String appointmentDate;
}
