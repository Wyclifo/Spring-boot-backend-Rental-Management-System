package com.example.apartmentmanagement.util;

import java.util.UUID;

public class InvoiceNumberUtil {
    public static String generateInvoiceNumber() {
        return "INV-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
}
