package com.doctorfinder.notification.dto;

import lombok.Data;

/** doctor.approved → congratulations email to doctor */
@Data
public class DoctorApprovedEvent {
    private Long doctorId;
    private Long userId;
    private String email;
    private String name;
    private String specialization;
    private String qualification;
    private Integer experienceYears;
    private Double consultationFee;
    private Double onlineFee;
    private String languagesSpoken;
    private String contactEmail;
    private String status;
    private String city;
    private String state;
    private String clinicName;
}
