package com.doctorfinder.notification.consumer;

import com.doctorfinder.notification.dto.DoctorApprovedEvent;
import com.doctorfinder.notification.dto.DoctorPendingVerificationEvent;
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
public class DoctorNotificationConsumer {

    private final EmailService emailService;

    @Value("${app.frontend-url}")
    private String frontendUrl;

    // ── doctor.pending.verification ───────────────────────────────────────────

    @KafkaListener(topics = "doctor.pending.verification", groupId = "notification-service-group")
    public void onDoctorPendingVerification(DoctorPendingVerificationEvent event) {
        log.info("doctor.pending.verification: doctorId={}", event.getDoctorId());
        try {
            // Email to doctor: we received your registration
            emailService.sendHtml(
                    event.getEmail(),
                    "Your DoctorFinder Registration is Under Review",
                    "doctor-pending",
                    Map.of(
                            "name",           event.getName(),
                            "specialization", event.getSpecialization(),
                            "clinicName",     event.getClinicName(),
                            "city",           event.getCity(),
                            "frontendUrl",    frontendUrl
                    )
            );
        } catch (Exception e) {
            log.error("Failed to send doctor-pending email to {}: {}", event.getEmail(), e.getMessage());
        }
    }

    // ── doctor.approved ───────────────────────────────────────────────────────

    @KafkaListener(topics = "doctor.approved", groupId = "notification-service-group")
    public void onDoctorApproved(DoctorApprovedEvent event) {
        log.info("doctor.approved: doctorId={}", event.getDoctorId());
        try {
            emailService.sendHtml(
                    event.getEmail(),
                    "Congratulations! Your DoctorFinder Profile is Live",
                    "doctor-approved",
                    Map.of(
                            "name",             event.getName(),
                            "specialization",   event.getSpecialization(),
                            "clinicName",       event.getClinicName(),
                            "city",             event.getCity(),
                            "consultationFee",  event.getConsultationFee(),
                            "dashboardUrl",     frontendUrl + "/doctor/dashboard",
                            "frontendUrl",      frontendUrl
                    )
            );
        } catch (Exception e) {
            log.error("Failed to send doctor-approved email to {}: {}", event.getEmail(), e.getMessage());
        }
    }
}
