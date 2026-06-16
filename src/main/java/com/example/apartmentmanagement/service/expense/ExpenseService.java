package com.example.apartmentmanagement.service.expense;

import com.example.apartmentmanagement.dto.expense.ExpenseRequestDTO;
import com.example.apartmentmanagement.dto.expense.ExpenseResponseDTO;
import com.example.apartmentmanagement.dto.expense.MonthlyExpenseReportDTO;

import java.util.List;

public interface ExpenseService {
    ExpenseResponseDTO createExpense(ExpenseRequestDTO dto);

    ExpenseResponseDTO updateExpense(
            Long id,
            ExpenseRequestDTO dto
    );

    ExpenseResponseDTO getExpense(Long id);

    List<ExpenseResponseDTO> getAllExpenses();

    void deleteExpense(Long id);

    MonthlyExpenseReportDTO monthlyReport(
            Integer year,
            Integer month
    );
}
