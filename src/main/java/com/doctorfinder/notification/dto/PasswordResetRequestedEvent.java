package com.doctorfinder.notification.dto;

import lombok.Data;

/** password.reset.requested → OTP email */
@Data
public class PasswordResetRequestedEvent {
    private Long userId;
    private String email;
    private String name;
    private String otp;
    private int expiryMinutes;
}
