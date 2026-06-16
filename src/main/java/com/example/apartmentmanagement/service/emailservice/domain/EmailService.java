package com.example.apartmentmanagement.service.emailservice.domain;

import com.example.apartmentmanagement.model.Payment;

public interface EmailService {
    void sendReceipt(Payment payment);
    void sendComplaintEmail(String to, String subject, String body);
    void sendRecoveryEmail(String to, String subject, String body);
}
