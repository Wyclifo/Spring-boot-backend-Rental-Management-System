package com.example.apartmentmanagement.dto.dashboard;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AdminDashboardDTO {
    private Long totalUnits;
    private Long occupiedUnits;
    private Long vacantUnits;

    private BigDecimal monthlyRevenue;
    private BigDecimal outstandingRent;

    private Long openComplaints;
    private Long openMaintenanceRequests;
}
