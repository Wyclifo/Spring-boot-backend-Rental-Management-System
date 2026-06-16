package com.example.apartmentmanagement.dto.lease;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Builder
@Data
public class LeaseResponseDto {
    private Long leaseId;

    private String tenantName;

    private String unitNumber;

    private LocalDate startDate;

    private LocalDate endDate;

    private BigDecimal depositAmount;

    private String status;
}
