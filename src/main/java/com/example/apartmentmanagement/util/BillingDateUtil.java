package com.example.apartmentmanagement.util;

import java.time.LocalDate;

public class BillingDateUtil {
    public static boolean isWithinGracePeriod(LocalDate dueDate, LocalDate currentDate) {
        LocalDate graceEnd = dueDate.plusDays(3);
        return !currentDate.isAfter(graceEnd);
    }

    public static boolean isOverdue(LocalDate dueDate, LocalDate currentDate) {
        return currentDate.isAfter(dueDate.plusDays(3));
    }
}
