package com.example.apartmentmanagement.dto.lease;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class LeaseRequestDto {
    private Long tenantId;

    private Long unitId;

    private LocalDate startDate;

    private BigDecimal depositAmount;
}
