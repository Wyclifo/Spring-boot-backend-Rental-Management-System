package com.example.apartmentmanagement.dto.expense;

import com.example.apartmentmanagement.enumnumbers.ExpenseCategory;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Builder
public class ExpenseResponseDTO {
    private Long id;

    private ExpenseCategory category;

    private BigDecimal amount;

    private String description;

    private LocalDate expenseDate;

    private Long recordedById;

    private String recordedByName;

    private LocalDateTime createdAt;
}
