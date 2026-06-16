package com.example.apartmentmanagement.service.mpesa;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class MpesaService {
    public String initiateStkPush(String phone, BigDecimal amount, String invoiceNumber) {

        // 🔥 In real system: call Daraja API here
        // For now: simulate checkout request ID

        String checkoutRequestId = "ws_CO_" + System.currentTimeMillis();

        // Send to Safaricom API:
        // - phone
        // - amount
        // - accountReference = invoiceNumber

        return checkoutRequestId;
    }
}
