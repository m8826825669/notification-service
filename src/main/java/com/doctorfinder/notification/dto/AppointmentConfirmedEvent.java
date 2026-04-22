package com.doctorfinder.notification.dto;

import lombok.Data;

/** appointment.confirmed → payment success confirmation to patient */
@Data
public class AppointmentConfirmedEvent {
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
    private String razorpayPaymentId;
    private Double amountPaid;
}
