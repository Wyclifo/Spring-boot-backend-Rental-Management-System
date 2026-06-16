package com.example.apartmentmanagement.controller.payment;

import com.example.apartmentmanagement.dto.payment.PaymentRequestDTO;
import com.example.apartmentmanagement.dto.payment.PaymentResponseDTO;
import com.example.apartmentmanagement.service.domain.PaymentService;
import com.example.apartmentmanagement.util.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {
    private final PaymentService paymentService;

    @PostMapping("/pay")
    public ApiResponse<PaymentResponseDTO> pay(@RequestBody PaymentRequestDTO dto) {

        PaymentResponseDTO response = paymentService.acceptPayment(dto);

        return new ApiResponse<>(
                true,
                "Payment processed successfully",
                response
        );
    }
    @GetMapping("/invoice/{invoiceId}")
    public ApiResponse<List<PaymentResponseDTO>> getByInvoice(@PathVariable Long invoiceId) {

        List<PaymentResponseDTO> payments = paymentService.getPaymentsByInvoice(invoiceId);

        return new ApiResponse<>(
                true,
                "Payment history retrieved successfully",
                payments
        );
    }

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
