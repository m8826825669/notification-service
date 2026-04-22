package com.doctorfinder.notification.dto;

import lombok.Data;

/** doctor.pending.verification → admin alert + doctor acknowledgement email */
@Data
public class DoctorPendingVerificationEvent {
    private Long doctorId;
    private Long userId;
    private String email;
    private String name;
    private String specialization;
    private String qualification;
    private String clinicName;
    private String city;
    private String state;
}
