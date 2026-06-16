package com.example.apartmentmanagement.util;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.YearMonth;

public class RentProrationUtil {
    public static BigDecimal calculateProratedRent(BigDecimal fullRent, LocalDate startDate) {

        YearMonth currentMonth = YearMonth.now();

        LocalDate monthStart = currentMonth.atDay(1);
        LocalDate monthEnd = currentMonth.atEndOfMonth();

        int totalDaysInMonth = monthEnd.getDayOfMonth();

        // If lease started before this month → full rent applies
        if (startDate.isBefore(monthStart)) {
            return fullRent;
        }

        // If started within this month → prorate
        long activeDays = monthEnd.getDayOfMonth() - startDate.getDayOfMonth() + 1;

        BigDecimal dailyRate = fullRent.divide(
                BigDecimal.valueOf(totalDaysInMonth),
                2,
                RoundingMode.HALF_UP
        );

        return dailyRate.multiply(BigDecimal.valueOf(activeDays));
    }
}
