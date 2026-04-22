package com.doctorfinder.notification.consumer;

import com.doctorfinder.notification.dto.PasswordResetRequestedEvent;
import com.doctorfinder.notification.dto.UserRegisteredEvent;
import com.doctorfinder.notification.service.EmailService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
@RequiredArgsConstructor
@Slf4j
public class AuthNotificationConsumer {

    private final EmailService emailService;

    @Value("${app.frontend-url}")
    private String frontendUrl;

    // ── user.registered ───────────────────────────────────────────────────────

    @KafkaListener(topics = "user.registered", groupId = "notification-service-group")
    public void onUserRegistered(UserRegisteredEvent event) {
        log.info("user.registered: userId={}, email={}", event.getUserId(), event.getEmail());
        try {
            emailService.sendHtml(
                    event.getEmail(),
                    "Welcome to DoctorFinder!",
                    "welcome",
                    Map.of(
                            "name",        event.getName(),
                            "role",        event.getRole(),
                            "loginUrl",    frontendUrl + "/login",
                            "frontendUrl", frontendUrl
                    )
            );
        } catch (Exception e) {
            log.error("Failed to send welcome email to {}: {}", event.getEmail(), e.getMessage());
        }
    }

    // ── password.reset.requested ──────────────────────────────────────────────

    @KafkaListener(topics = "password.reset.requested", groupId = "notification-service-group")
    public void onPasswordResetRequested(PasswordResetRequestedEvent event) {
        log.info("password.reset.requested: userId={}, email={}", event.getUserId(), event.getEmail());
        try {
            emailService.sendHtml(
                    event.getEmail(),
                    "Your DoctorFinder Password Reset OTP",
                    "otp",
                    Map.of(
                            "name",          event.getName(),
                            "otp",           event.getOtp(),
                            "expiryMinutes", event.getExpiryMinutes(),
                            "frontendUrl",   frontendUrl
                    )
            );
        } catch (Exception e) {
            log.error("Failed to send OTP email to {}: {}", event.getEmail(), e.getMessage());
        }
    }
}
