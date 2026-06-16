package com.example.apartmentmanagement.dto.tenant;

import lombok.Data;

@Data
public class TenantRequestDto {
    private Long userId;

    private String occupation;

    private String nationalId;

    private String emergencyContactName;

    private String emergencyContactPhone;
}
