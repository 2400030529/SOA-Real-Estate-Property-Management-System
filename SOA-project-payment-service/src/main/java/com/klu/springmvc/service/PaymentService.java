
package com.klu.springmvc.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.klu.springmvc.client.BookingClient;
import com.klu.springmvc.dto.PaymentRequest;
import com.klu.springmvc.dto.PaymentResponse;
import com.klu.springmvc.entity.Payment;
import com.klu.springmvc.repository.PaymentRepository;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final BookingClient bookingClient;
    private final EmailService emailService;

    public PaymentService(
            PaymentRepository paymentRepository,
            BookingClient bookingClient,
            EmailService emailService) {

        this.paymentRepository = paymentRepository;
        this.bookingClient = bookingClient;
        this.emailService = emailService;
    }

    public PaymentResponse processPayment(PaymentRequest request) {

        if (request.getAmount() == null ||
                request.getAmount().signum() <= 0) {
            throw new IllegalArgumentException(
                    "Payment amount must be greater than zero");
        }

        if (paymentRepository.findByBookingId(
                request.getBookingId()).isPresent()) {
            throw new IllegalArgumentException(
                    "Payment already exists for this booking");
        }

        // Simulated payment processing
        String transactionId = "TXN-" + UUID.randomUUID();

        Payment payment = new Payment();

        payment.setBookingId(request.getBookingId());
        payment.setUserId(request.getUserId());
        payment.setAmount(request.getAmount());
        payment.setPaymentDate(LocalDateTime.now());
        payment.setTransactionId(transactionId);
        payment.setStatus("SUCCESS");

        // Update booking after payment success
        bookingClient.updateBookingStatus(
                request.getBookingId(), "CONFIRMED");

        Payment savedPayment = paymentRepository.save(payment);

        boolean emailSent = false;

        try {
            emailService.sendPaymentConfirmation(
                    request.getEmail(),
                    request.getBookingId(),
                    request.getAmount().toPlainString(),
                    transactionId
            );

            emailSent = true;

        } catch (Exception exception) {
            emailSent = false;
        }

        String message = emailSent
                ? "Payment successful! Booking confirmed. Email sent."
                : "Payment successful! Booking confirmed, but email failed.";

        return new PaymentResponse(
                message,
                savedPayment.getId(),
                savedPayment.getBookingId(),
                savedPayment.getStatus(),
                savedPayment.getTransactionId(),
                emailSent
        );
    }

    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }

    public Payment getPaymentById(Long id) {
        return paymentRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Payment not found"));
    }
}
