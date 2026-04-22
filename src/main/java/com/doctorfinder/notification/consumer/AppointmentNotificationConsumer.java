package com.doctorfinder.notification.consumer;

import com.doctorfinder.notification.dto.AppointmentBookedEvent;
import com.doctorfinder.notification.dto.AppointmentCancelledEvent;
import com.doctorfinder.notification.dto.AppointmentCompletedEvent;
import com.doctorfinder.notification.dto.AppointmentConfirmedEvent;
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
public class AppointmentNotificationConsumer {

    private final EmailService emailService;

    @Value("${app.frontend-url}")
    private String frontendUrl;

    // ── appointment.booked ────────────────────────────────────────────────────

    @KafkaListener(topics = "appointment.booked", groupId = "notification-service-group")
    public void onAppointmentBooked(AppointmentBookedEvent event) {
        log.info("appointment.booked: appointmentId={}, patient={}", event.getAppointmentId(), event.getPatientEmail());
        try {
            emailService.sendHtml(
                    event.getPatientEmail(),
                    "Your Appointment is Booked — Complete Payment to Confirm",
                    "appointment-booked",
                    Map.of(
                            "patientName",          event.getPatientName(),
                            "doctorName",           event.getDoctorName(),
                            "doctorSpecialization", event.getDoctorSpecialization(),
                            "clinicName",           event.getClinicName(),
                            "appointmentDate",      event.getAppointmentDate(),
                            "appointmentTime",      event.getAppointmentTime(),
                            "consultationFee",      event.getConsultationFee(),
                            "paymentUrl",           frontendUrl + "/appointments/" + event.getAppointmentId() + "/pay",
                            "frontendUrl",          frontendUrl
                    )
            );
        } catch (Exception e) {
            log.error("Failed to send appointment-booked email: {}", e.getMessage());
        }
    }

    // ── appointment.confirmed (payment captured) ──────────────────────────────

    @KafkaListener(topics = "appointment.confirmed", groupId = "notification-service-group")
    public void onAppointmentConfirmed(AppointmentConfirmedEvent event) {
        log.info("appointment.confirmed: appointmentId={}", event.getAppointmentId());
        try {
            emailService.sendHtml(
                    event.getPatientEmail(),
                    "Appointment Confirmed! See You Soon",
                    "appointment-confirmed",
                    Map.of(
                            "patientName",          event.getPatientName(),
                            "doctorName",           event.getDoctorName(),
                            "doctorSpecialization", event.getDoctorSpecialization(),
                            "clinicName",           event.getClinicName(),
                            "appointmentDate",      event.getAppointmentDate(),
                            "appointmentTime",      event.getAppointmentTime(),
                            "razorpayPaymentId",    event.getRazorpayPaymentId(),
                            "amountPaid",           event.getAmountPaid(),
                            "appointmentsUrl",      frontendUrl + "/appointments",
                            "frontendUrl",          frontendUrl
                    )
            );
        } catch (Exception e) {
            log.error("Failed to send appointment-confirmed email: {}", e.getMessage());
        }
    }

    // ── appointment.cancelled ─────────────────────────────────────────────────

    @KafkaListener(topics = "appointment.cancelled", groupId = "notification-service-group")
    public void onAppointmentCancelled(AppointmentCancelledEvent event) {
        log.info("appointment.cancelled: appointmentId={}, by={}", event.getAppointmentId(), event.getCancelledBy());
        try {
            emailService.sendHtml(
                    event.getPatientEmail(),
                    "Your Appointment Has Been Cancelled",
                    "appointment-cancelled",
                    Map.of(
                            "patientName",     event.getPatientName(),
                            "doctorName",      event.getDoctorName(),
                            "appointmentDate", event.getAppointmentDate(),
                            "appointmentTime", event.getAppointmentTime(),
                            "cancelledBy",     event.getCancelledBy(),
                            "reason",          event.getReason() != null ? event.getReason() : "No reason provided",
                            "bookUrl",         frontendUrl + "/doctors",
                            "frontendUrl",     frontendUrl
                    )
            );
        } catch (Exception e) {
            log.error("Failed to send appointment-cancelled email: {}", e.getMessage());
        }
    }

    // ── appointment.completed ─────────────────────────────────────────────────

    @KafkaListener(topics = "appointment.completed", groupId = "notification-service-group")
    public void onAppointmentCompleted(AppointmentCompletedEvent event) {
        log.info("appointment.completed: appointmentId={}", event.getAppointmentId());
        try {
            emailService.sendHtml(
                    event.getPatientEmail(),
                    "How Was Your Visit? Leave a Review",
                    "appointment-completed",
                    Map.of(
                            "patientName",          event.getPatientName(),
                            "doctorName",           event.getDoctorName(),
                            "doctorSpecialization", event.getDoctorSpecialization(),
                            "appointmentDate",      event.getAppointmentDate(),
                            "reviewUrl",            frontendUrl + "/doctors/" + event.getDoctorId() + "/review",
                            "frontendUrl",          frontendUrl
                    )
            );
        } catch (Exception e) {
            log.error("Failed to send appointment-completed email: {}", e.getMessage());
        }
    }
}
