package com.doctorfinder.notification.consumer;

import com.doctorfinder.notification.dto.PaymentRefundInitiatedEvent;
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
public class PaymentNotificationConsumer {

    private final EmailService emailService;

    @Value("${app.frontend-url}")
    private String frontendUrl;

    // ── payment.refund.initiated ──────────────────────────────────────────────

    @KafkaListener(topics = "payment.refund.initiated", groupId = "notification-service-group")
    public void onRefundInitiated(PaymentRefundInitiatedEvent event) {
        log.info("payment.refund.initiated: appointmentId={}, refundId={}", event.getAppointmentId(), event.getRefundId());
        try {
            double amountInRupees = event.getRefundAmountInPaise() / 100.0;

            emailService.sendHtml(
                    event.getPatientEmail(),
                    "Your Refund Has Been Initiated",
                    "payment-refund",
                    Map.of(
                            "patientName",   event.getPatientName() != null ? event.getPatientName() : "Patient",
                            "refundId",      event.getRefundId(),
                            "amountInRupees", amountInRupees,
                            "currency",      event.getCurrency(),
                            "paymentId",     event.getRazorpayPaymentId(),
                            "frontendUrl",   frontendUrl
                    )
            );
        } catch (Exception e) {
            log.error("Failed to send refund email for appointmentId={}: {}", event.getAppointmentId(), e.getMessage());
        }
    }
}
