package com.example.apartmentmanagement.repository;

import com.example.apartmentmanagement.enumnumbers.ExpenseCategory;
import com.example.apartmentmanagement.model.Expense;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {
    List<Expense> findByCategory(ExpenseCategory category);

    List<Expense> findByExpenseDateBetween(
            LocalDate start,
            LocalDate end
    );
    @Query("""
        SELECT COALESCE(SUM(e.amount),0)
        FROM Expense e
        WHERE MONTH(e.expenseDate) = MONTH(CURRENT_DATE)
        AND YEAR(e.expenseDate) = YEAR(CURRENT_DATE)
    """)
    BigDecimal getMonthlyExpenses();
}
