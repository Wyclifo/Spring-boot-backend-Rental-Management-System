package com.example.apartmentmanagement.dto.dashboard;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TenantDashboardDTO {
    private Long leaseId;
    private LocalDate leaseStart;
    private LocalDate leaseEnd;

    private BigDecimal outstandingBalance;

    private Integer maintenanceRequests;
    private Long visitors;
    private Long recentPayments;
}
