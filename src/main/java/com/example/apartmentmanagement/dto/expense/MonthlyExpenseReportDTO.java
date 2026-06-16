package com.example.apartmentmanagement.dto.expense;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
@Builder
public class MonthlyExpenseReportDTO {
    private Integer year;

    private Integer month;

    private BigDecimal totalExpenses;

    private List<ExpenseResponseDTO> expenses;
}
