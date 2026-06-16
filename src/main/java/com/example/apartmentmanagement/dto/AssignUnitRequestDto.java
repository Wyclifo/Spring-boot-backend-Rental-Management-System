package com.example.apartmentmanagement.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AssignUnitRequestDto {
    @NotNull(message = "Tenant ID is required")
    private Long tenantId;

    @NotNull(message = "Unit ID is required")
    private Long unitId;

    @NotNull(message = "Lease start date is required")
    @FutureOrPresent(message = "Start date cannot be in the past")
    private LocalDate startDate;

    @NotNull(message = "Deposit amount is required")
    @DecimalMin(value = "0.0", inclusive = true,
            message = "Deposit amount cannot be negative")
    private BigDecimal depositAmount;
}
