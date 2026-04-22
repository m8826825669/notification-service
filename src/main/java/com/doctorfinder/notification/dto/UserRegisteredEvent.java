package com.doctorfinder.notification.dto;

import lombok.Data;

// ─── auth topics ─────────────────────────────────────────────────────────────

/** user.registered → welcome email */
@Data
public class UserRegisteredEvent {
    private Long userId;
    private String email;
    private String name;
    private String role;         // PATIENT or DOCTOR
}
