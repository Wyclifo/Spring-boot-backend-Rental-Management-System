package com.example.apartmentmanagement.dto.dashboard;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AccountantDashboardDTO {
    private BigDecimal todaysCollections;
    private BigDecimal monthlyRevenue;
    private BigDecimal outstandingInvoices;
    private BigDecimal expenses;
    private BigDecimal profitOrLoss;
}
