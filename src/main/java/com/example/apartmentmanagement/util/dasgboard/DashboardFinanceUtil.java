package com.example.apartmentmanagement.util.dasgboard;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class DashboardFinanceUtil {
    private DashboardFinanceUtil() {}

    public static BigDecimal calculateProfitOrLoss(
            BigDecimal revenue,
            BigDecimal expenses
    ) {
        if (revenue == null) revenue = BigDecimal.ZERO;
        if (expenses == null) expenses = BigDecimal.ZERO;

        return revenue.subtract(expenses)
                .setScale(2, RoundingMode.HALF_UP);
    }

    public static BigDecimal safe(BigDecimal value) {
        return value == null ? BigDecimal.ZERO : value;
    }
}
