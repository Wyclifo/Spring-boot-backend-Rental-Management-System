package com.example.apartmentmanagement.controller.payment;


import com.example.apartmentmanagement.dto.mpesa.MpesaCallbackDTO;
import com.example.apartmentmanagement.service.domain.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/mpesa/callback")
@RequiredArgsConstructor
public class MpesaCallbackController {

    private final PaymentService paymentService;

    @PostMapping
    public void handleCallback(@RequestBody MpesaCallbackDTO dto) {

        paymentService.processMpesaPayment(
                dto.getInvoiceNumber(),
                dto.getAmount(),
                dto.getMpesaReceiptNumber(),
                dto.getPhoneNumber()
        );
    }
}
