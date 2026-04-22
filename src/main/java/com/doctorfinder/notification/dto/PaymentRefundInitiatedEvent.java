package com.doctorfinder.notification.dto;

import lombok.Data;

/** payment.refund.initiated → refund confirmation email to patient */
@Data
public class PaymentRefundInitiatedEvent {
    private Long appointmentId;
    private Long userId;
    private Long doctorId;
    private String patientEmail;
    private String patientName;
    private String razorpayPaymentId;
    private String refundId;
    private Long refundAmountInPaise;
    private String currency;
}
