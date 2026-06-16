package com.example.apartmentmanagement.dto.tenant;

import lombok.Data;

@Data
public class TransferTenantDto {
    private Long tenantId;

    private Long newUnitId;
}
