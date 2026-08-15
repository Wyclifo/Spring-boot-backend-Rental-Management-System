package com.example.apartmentmanagement.controller.payment;
import com.example.apartmentmanagement.model.Payment;
import com.example.apartmentmanagement.repository.PaymentRepository;
import com.example.apartmentmanagement.service.receipts.ReceiptPdfService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
@RequestMapping("/api/pdf")
@RequiredArgsConstructor
public class PdfController {
  private final PaymentRepository paymentRepository;
  private final ReceiptPdfService receiptPdfService;

    @PreAuthorize("hasAuthority('RECEIPT_DOWNLOAD')")
    @GetMapping("/receipt/{paymentId}")
    public ResponseEntity<byte[]> downloadReceipt(@PathVariable Long paymentId) {

        Payment payment = paymentRepository.findById(paymentId)
                .orElseThrow();

        byte[] pdf = receiptPdfService.generateReceipt(payment);

        return ResponseEntity.ok()
                .header("Content-Type", "application/pdf")
                .header("Content-Disposition", "attachment; filename=receipt-" + paymentId + ".pdf")
                .body(pdf);
    }
}
