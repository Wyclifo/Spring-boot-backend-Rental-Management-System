package com.example.apartmentmanagement.service.domain;

import com.example.apartmentmanagement.dto.payment.PaymentRequestDTO;
import com.example.apartmentmanagement.dto.payment.PaymentResponseDTO;

import java.math.BigDecimal;
import java.util.List;

public interface PaymentService {
    PaymentResponseDTO acceptPayment(PaymentRequestDTO dto);

    List<PaymentResponseDTO> getPaymentsByInvoice(Long invoiceId);

    PaymentResponseDTO reversePayment(Long paymentId);

     void processMpesaPayment(
            String invoiceNumber,
            BigDecimal amount,
            String reference,
            String phoneNumber
    );
}
