
package com.klu.springmvc.dto;

public class PaymentResponse {

    private String message;
    private Long paymentId;
    private Long bookingId;
    private String paymentStatus;
    private String transactionId;
    private boolean emailSent;

    public PaymentResponse() {
    }

    public PaymentResponse(String message, Long paymentId,
            Long bookingId, String paymentStatus,
            String transactionId, boolean emailSent) {

        this.message = message;
        this.paymentId = paymentId;
        this.bookingId = bookingId;
        this.paymentStatus = paymentStatus;
        this.transactionId = transactionId;
        this.emailSent = emailSent;
    }

    public String getMessage() {
        return message;
    }

    public Long getPaymentId() {
        return paymentId;
    }

    public Long getBookingId() {
        return bookingId;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public boolean isEmailSent() {
        return emailSent;
    }
}
