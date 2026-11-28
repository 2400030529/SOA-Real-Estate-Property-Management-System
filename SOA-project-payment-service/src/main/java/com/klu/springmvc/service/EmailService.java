
package com.klu.springmvc.service;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private final JavaMailSender mailSender;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void sendPaymentConfirmation(
            String email,
            Long bookingId,
            String amount,
            String transactionId) {

        SimpleMailMessage message = new SimpleMailMessage();

        message.setTo(email);
        message.setSubject("Payment Confirmation");

        message.setText(
                "Dear Customer,\n\n" +
                "Your payment was successful.\n" +
                "Booking ID: " + bookingId + "\n" +
                "Amount: " + amount + "\n" +
                "Transaction ID: " + transactionId + "\n\n" +
                "Your booking has been confirmed.\n\n" +
                "Thank you!"
        );

        mailSender.send(message);
    }
}
