package com.example.apartmentmanagement.dto.tenant;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TransferTenantRequestDto {
    @NotNull(message = "Tenant ID is required")
    private Long tenantId;

    @NotNull(message = "New Unit ID is required")
    private Long newUnitId;

    @NotNull(message = "Transfer date is required")
    @FutureOrPresent(message = "Transfer date cannot be in the past")
    private LocalDate transferDate;
}
