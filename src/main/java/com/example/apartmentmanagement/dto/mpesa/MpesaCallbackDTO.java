package com.example.apartmentmanagement.dto.mpesa;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
@Getter
@Setter
public class MpesaCallbackDTO {
    private String invoiceNumber;
    private BigDecimal amount;
    private String mpesaReceiptNumber;
    private String phoneNumber;
}
