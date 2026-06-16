package com.example.apartmentmanagement.util;

public class VisitorValidationUtil {
    public static void validatePhone(String phone) {
        if (phone != null && !phone.matches("^\\+?[0-9]{7,15}$")) {
            throw new IllegalArgumentException("Invalid phone number format");
        }
    }

    public static void validateNationalId(String id) {
        if (id != null && id.length() < 5) {
            throw new IllegalArgumentException("Invalid national ID");
        }
    }
}
