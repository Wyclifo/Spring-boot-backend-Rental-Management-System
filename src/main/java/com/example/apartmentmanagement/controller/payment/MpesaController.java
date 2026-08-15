package com.example.apartmentmanagement.controller.payment;

import com.example.apartmentmanagement.service.mpesa.MpesaService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
@RestController
@RequestMapping("/api/mpesa")
@RequiredArgsConstructor
public class MpesaController {
    private final MpesaService mpesaService;
    @PreAuthorize("hasAuthority('MPESA_STK_PUSH')")
    @PostMapping("/stk-push")
    public String stkPush(
            @RequestParam String phone,
            @RequestParam BigDecimal amount,
            @RequestParam String invoiceNumber
    ) {
        return mpesaService.initiateStkPush(phone, amount, invoiceNumber);
    }
}
