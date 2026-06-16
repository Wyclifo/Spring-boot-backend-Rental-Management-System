package com.example.apartmentmanagement.util;


import java.math.BigDecimal;
import java.time.LocalDate;

public class LateFeeCalculatorUtil {

    private static final BigDecimal DAILY_RATE = new BigDecimal("0.02"); // 2%

    public static BigDecimal calculateLateFee(BigDecimal amount, LocalDate dueDate, LocalDate currentDate) {

        if (!currentDate.isAfter(dueDate)) {
            return BigDecimal.ZERO;
        }

        long daysLate = java.time.temporal.ChronoUnit.DAYS.between(dueDate, currentDate);

        return amount
                .multiply(DAILY_RATE)
                .multiply(BigDecimal.valueOf(daysLate));
    }
}
