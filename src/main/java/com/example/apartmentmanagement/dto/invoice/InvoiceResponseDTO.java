package com.example.apartmentmanagement.dto.invoice;

import com.example.apartmentmanagement.model.Invoice;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class InvoiceResponseDTO {
    private Long id;
    private String invoiceNumber;
    private Long leaseId;
    private BigDecimal amount;
    private LocalDate dueDate;
    private Invoice.InvoiceStatus status;
    private LocalDateTime createdAt;
}
