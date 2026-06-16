package com.example.apartmentmanagement.dto.expense;

import com.example.apartmentmanagement.enumnumbers.ExpenseCategory;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class ExpenseRequestDTO {
    @NotNull
    private ExpenseCategory category;

    @NotNull
    @DecimalMin("0.01")
    private BigDecimal amount;

    @Size(max = 1000)
    private String description;

    @NotNull
    private LocalDate expenseDate;
}
