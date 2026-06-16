package com.example.apartmentmanagement.dto.payment;

import com.example.apartmentmanagement.model.Payment;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class PaymentRequestDTO {
    private Long invoiceId;
    private BigDecimal amount;
    private Payment.PaymentMethod paymentMethod;
    private String reference;
    private String phoneNumber;
}
