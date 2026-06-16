package com.example.apartmentmanagement.dto.tenant;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TransferTenantResponseDto {
    private Long tenantId;

    private String fullName;

    private String oldUnit;

    private String newUnit;

    private LocalDate transferDate;

    private String status;
}
