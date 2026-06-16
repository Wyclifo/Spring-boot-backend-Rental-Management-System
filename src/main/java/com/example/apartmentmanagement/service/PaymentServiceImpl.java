package com.example.apartmentmanagement.service;

import com.example.apartmentmanagement.dto.payment.PaymentRequestDTO;
import com.example.apartmentmanagement.dto.payment.PaymentResponseDTO;
import com.example.apartmentmanagement.model.Invoice;
import com.example.apartmentmanagement.model.Payment;
import com.example.apartmentmanagement.repository.InvoiceRepository;
import com.example.apartmentmanagement.repository.PaymentRepository;
import com.example.apartmentmanagement.service.domain.PaymentService;
import com.example.apartmentmanagement.service.emailservice.EmailServiceImpl;
import com.example.apartmentmanagement.service.smsservice.SmsService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {
    private final PaymentRepository paymentRepository;
    private final InvoiceRepository invoiceRepository;
    private final EmailServiceImpl emailService;
    private final SmsService smsService;


    @Override
    public PaymentResponseDTO acceptPayment(PaymentRequestDTO dto) {
        Invoice invoice = invoiceRepository.findById(dto.getInvoiceId())
                .orElseThrow(() -> new RuntimeException("Invoice not found"));
        Payment payment = new Payment();
        payment.setInvoice(invoice);
        payment.setAmount(dto.getAmount());
        payment.setPaymentMethod(dto.getPaymentMethod());
        payment.setReference(dto.getReference());
        payment.setPhoneNumber(dto.getPhoneNumber());
        payment = paymentRepository.save(payment);
        //  AUTO RECONCILIATION
        invoice.setStatus(Invoice.InvoiceStatus.PAID);
        invoiceRepository.save(invoice);
        return mapToDTO(payment);
    }

    @Override
    public List<PaymentResponseDTO> getPaymentsByInvoice(Long invoiceId) {
        return paymentRepository.findByInvoiceId(invoiceId)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public PaymentResponseDTO reversePayment(Long paymentId) {

        Payment payment = paymentRepository.findById(paymentId)
                .orElseThrow(() -> new RuntimeException("Payment not found"));

        if (payment.isReversed()) {
            throw new RuntimeException("Payment already reversed");
        }

        payment.setReversed(true);
        payment.setStatus(Payment.PaymentStatus.REVERSED);
        // revert invoice status
        Invoice invoice = payment.getInvoice();
        invoice.setStatus(Invoice.InvoiceStatus.PENDING);

        invoiceRepository.save(invoice);

        return mapToDTO(paymentRepository.save(payment));
    }
    private PaymentResponseDTO mapToDTO(Payment payment) {
        PaymentResponseDTO dto = new PaymentResponseDTO();
        dto.setId(payment.getId());
        dto.setInvoiceId(payment.getInvoice().getId());
        dto.setAmount(payment.getAmount());
        dto.setPaymentMethod(payment.getPaymentMethod());
        dto.setReference(payment.getReference());
        dto.setStatus(payment.getStatus());
        dto.setReversed(payment.isReversed());
        dto.setCreatedAt(payment.getCreatedAt());
        return dto;
    }
    @Override
    public void processMpesaPayment(
            String invoiceNumber,
            BigDecimal amount,
            String reference,
            String phoneNumber
    ) {

        Invoice invoice = invoiceRepository.findByInvoiceNumber(invoiceNumber)
                .orElseThrow(() -> new RuntimeException("Invoice not found"));
        Payment payment = new Payment();
        payment.setInvoice(invoice);
        payment.setAmount(amount);
        payment.setPaymentMethod(Payment.PaymentMethod.MPESA);
        payment.setReference(reference);
        payment.setPhoneNumber(phoneNumber);

        paymentRepository.save(payment);

        // AUTO MARK INVOICE AS PAID
        invoice.setStatus(Invoice.InvoiceStatus.PAID);
        invoiceRepository.save(invoice);
        // Email receipt
        emailService.sendReceipt(payment);
        smsService.sendSms(
                phoneNumber,
                "Payment received for invoice " + invoiceNumber
        );
    }
}
