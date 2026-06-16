package com.example.apartmentmanagement.service.expense;

import com.example.apartmentmanagement.dto.expense.ExpenseRequestDTO;
import com.example.apartmentmanagement.dto.expense.ExpenseResponseDTO;
import com.example.apartmentmanagement.dto.expense.MonthlyExpenseReportDTO;
import com.example.apartmentmanagement.model.Expense;
import com.example.apartmentmanagement.model.User;
import com.example.apartmentmanagement.repository.ExpenseRepository;
import com.example.apartmentmanagement.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor

public class ExpenseServiceImpl  implements ExpenseService {
    private final ExpenseRepository expenseRepository;
    private final UserRepository userRepository;

    @Override
    public ExpenseResponseDTO createExpense(ExpenseRequestDTO dto) {

        String email = Objects.requireNonNull(SecurityContextHolder.getContext()
                        .getAuthentication())
                .getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Expense expense = Expense.builder()
                .category(dto.getCategory())
                .amount(dto.getAmount())
                .description(dto.getDescription())
                .expenseDate(dto.getExpenseDate())
                .recordedBy(user)
                .build();

        return map(expenseRepository.save(expense));
    }

    @Override
    public ExpenseResponseDTO updateExpense(Long id,
                                            ExpenseRequestDTO dto) {

        Expense expense = expenseRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Expense not found"));

        expense.setCategory(dto.getCategory());
        expense.setAmount(dto.getAmount());
        expense.setDescription(dto.getDescription());
        expense.setExpenseDate(dto.getExpenseDate());

        return map(expenseRepository.save(expense));
    }

    @Override
    public ExpenseResponseDTO getExpense(Long id) {

        return map(expenseRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Expense not found")));
    }

    @Override
    public List<ExpenseResponseDTO> getAllExpenses() {

        return expenseRepository.findAll()
                .stream()
                .map(this::map)
                .toList();
    }

    @Override
    public void deleteExpense(Long id) {

        expenseRepository.deleteById(id);
    }

    @Override
    public MonthlyExpenseReportDTO monthlyReport(
            Integer year,
            Integer month) {

        YearMonth ym = YearMonth.of(year, month);

        LocalDate start = ym.atDay(1);
        LocalDate end = ym.atEndOfMonth();

        List<Expense> expenses =
                expenseRepository.findByExpenseDateBetween(start, end);

        BigDecimal total = expenses.stream()
                .map(Expense::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return MonthlyExpenseReportDTO.builder()
                .year(year)
                .month(month)
                .totalExpenses(total)
                .expenses(expenses.stream()
                        .map(this::map)
                        .toList())
                .build();
    }

    private ExpenseResponseDTO map(Expense expense) {

        return ExpenseResponseDTO.builder()
                .id(expense.getId())
                .category(expense.getCategory())
                .amount(expense.getAmount())
                .description(expense.getDescription())
                .expenseDate(expense.getExpenseDate())
                .recordedById(expense.getRecordedBy().getId())
                .recordedByName(
                        expense.getRecordedBy().getFirstName()
                                + " "
                                + expense.getRecordedBy().getLastName()
                )
                .createdAt(expense.getCreatedAt())
                .build();
    }
}
