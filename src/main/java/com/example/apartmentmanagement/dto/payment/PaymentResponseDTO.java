package com.example.apartmentmanagement.dto.payment;

import com.example.apartmentmanagement.model.Payment;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
@Getter
@Setter
public class PaymentResponseDTO {

    private Long id;
    private Long invoiceId;
    private BigDecimal amount;
    private Payment.PaymentMethod paymentMethod;
    private String reference;
    private Payment.PaymentStatus status;
    private boolean reversed;
    private LocalDateTime createdAt;

}
