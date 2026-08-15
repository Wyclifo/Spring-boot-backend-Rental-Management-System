package com.example.apartmentmanagement.controller.payment;

import com.example.apartmentmanagement.dto.payment.PaymentRequestDTO;
import com.example.apartmentmanagement.dto.payment.PaymentResponseDTO;
import com.example.apartmentmanagement.service.domain.PaymentService;
import com.example.apartmentmanagement.util.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {
    private final PaymentService paymentService;
    @PreAuthorize("hasAuthority('PAYMENT_PROCESS')")
    @PostMapping("/pay")
    public ApiResponse<PaymentResponseDTO> pay(@RequestBody PaymentRequestDTO dto) {

        PaymentResponseDTO response = paymentService.acceptPayment(dto);

        return new ApiResponse<>(
                true,
                "Payment processed successfully",
                response
        );
    }
    @PreAuthorize("hasAuthority('PAYMENT_VIEW_INVOICE')")
    @GetMapping("/invoice/{invoiceId}")
    public ApiResponse<List<PaymentResponseDTO>> getByInvoice(@PathVariable Long invoiceId) {

        List<PaymentResponseDTO> payments = paymentService.getPaymentsByInvoice(invoiceId);

        return new ApiResponse<>(
                true,
                "Payment history retrieved successfully",
                payments
        );
    }
    @PreAuthorize("hasAuthority('PAYMENT_REVERSE')")
    @PutMapping("/reverse/{paymentId}")
    public ApiResponse<PaymentResponseDTO> reverse(@PathVariable Long paymentId) {

        PaymentResponseDTO response = paymentService.reversePayment(paymentId);

        return new ApiResponse<>(
                true,
                "Payment reversed successfully",
                response
        );
    }
}
