package com.example.apartmentmanagement.service.emailservice;

import com.example.apartmentmanagement.model.Payment;
import com.example.apartmentmanagement.service.emailservice.domain.EmailService;
import com.example.apartmentmanagement.service.receipts.ReceiptPdfService;
import jakarta.mail.internet.MimeMessage;
import lombok.AllArgsConstructor;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class EmailServiceImpl implements EmailService {
    private final JavaMailSender mailSender;
    private final ReceiptPdfService receiptPdfService;

    @Async
    @Override
    public void sendReceipt(Payment payment) {

        try {

            byte[] pdf = receiptPdfService.generateReceipt(payment);

            MimeMessage message = mailSender.createMimeMessage();

            MimeMessageHelper helper =
                    new MimeMessageHelper(message, true);

            helper.setTo(payment.getInvoice()
                    .getLease()
                    .getTenant()
                    .getUser().
                    getEmail());

            helper.setSubject("Rent Payment Receipt");

            helper.setText(
                    """
                    Dear %s,

                    Your rent payment has been received successfully.

                    Invoice Number: %s
                    Amount Paid: %s
                    Payment Method: %s
                    Reference: %s

                    Your receipt is attached.

                    Thank you.

                    Apartment Management Team
                    """
                            .formatted(
                                    payment.getInvoice()
                                            .getLease()
                                            .getTenant()
                                            .getUser().getEmail(),

                                    payment.getInvoice()
                                            .getInvoiceNumber(),

                                    payment.getAmount(),

                                    payment.getPaymentMethod(),

                                    payment.getReference()
                            )
            );

            helper.addAttachment(
                    "Receipt-" +
                            payment.getReference() +
                            ".pdf",
                    new ByteArrayResource(pdf)
            );

            mailSender.send(message);

        } catch (Exception ex) {
            throw new RuntimeException("Failed to send email.", ex);
        }

    }

    @Override
    @Async
    public void sendComplaintEmail(String to, String subject, String body) {

        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject(subject);
        message.setText(body);
        message.setFrom("no-reply@apartment-system.com");

        mailSender.send(message);
    }
@Override
    @Async
    public void sendRecoveryEmail(String to, String subject, String body) {

        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true);

            helper.setTo(to);
            helper.setSubject(subject);
            helper.setText(body, true); // HTML enabled

            mailSender.send(message);

        } catch (Exception e) {
            throw new RuntimeException("Failed to send email", e);
        }
    }
}
