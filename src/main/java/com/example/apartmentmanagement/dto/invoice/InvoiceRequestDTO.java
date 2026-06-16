package com.example.apartmentmanagement.dto.invoice;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class InvoiceRequestDTO {
    private Long leaseId;
    private BigDecimal amount;
    private LocalDate dueDate;
}
