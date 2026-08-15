package com.example.apartmentmanagement.controller.expense;

import com.example.apartmentmanagement.dto.expense.ExpenseRequestDTO;
import com.example.apartmentmanagement.dto.expense.ExpenseResponseDTO;
import com.example.apartmentmanagement.dto.expense.MonthlyExpenseReportDTO;
import com.example.apartmentmanagement.service.expense.ExpenseService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/expenses")
@RequiredArgsConstructor
@Validated
public class ExpenseController {
    private final ExpenseService expenseService;

    @PreAuthorize("hasAuthority('EXPENSE_CREATE')")
    @PostMapping
    public ResponseEntity<ExpenseResponseDTO> createExpense(
            @Valid @RequestBody ExpenseRequestDTO request) {

        ExpenseResponseDTO response = expenseService.createExpense(request);

        return ResponseEntity
                .created(URI.create("/api/expenses/" + response.getId()))
                .body(response);
    }

    @PreAuthorize("hasAuthority('EXPENSE_UPDATE')")
    @PutMapping("/{id}")
    public ResponseEntity<ExpenseResponseDTO> updateExpense(
            @PathVariable Long id,
            @Valid @RequestBody ExpenseRequestDTO request) {

        return ResponseEntity.ok(
                expenseService.updateExpense(id, request)
        );
    }

    @PreAuthorize("hasAuthority('EXPENSE_VIEW_SINGLE')")
    @GetMapping("/{id}")
    public ResponseEntity<ExpenseResponseDTO> getExpense(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                expenseService.getExpense(id)
        );
    }

    @PreAuthorize("hasAuthority('EXPENSE_VIEW_ALL')")
    @GetMapping
    public ResponseEntity<List<ExpenseResponseDTO>> getAllExpenses() {

        return ResponseEntity.ok(
                expenseService.getAllExpenses()
        );
    }

    @PreAuthorize("hasAuthority('EXPENSE_DELETE')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteExpense(
            @PathVariable Long id) {

        expenseService.deleteExpense(id);

        return ResponseEntity.noContent().build();
    }

    @PreAuthorize("hasAuthority('EXPENSE_VIEW_REPORT')")
    @GetMapping("/reports/monthly")
    public ResponseEntity<MonthlyExpenseReportDTO> getMonthlyReport(

            @RequestParam
            @Min(2000)
            Integer year,

            @RequestParam
            @Min(1)
            @Max(12)
            Integer month) {

        return ResponseEntity.ok(
                expenseService.monthlyReport(year, month)
        );
    }
}
