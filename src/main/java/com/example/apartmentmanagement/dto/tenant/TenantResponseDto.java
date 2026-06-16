package com.example.apartmentmanagement.dto.tenant;

import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class TenantResponseDto {
    private Long id;

    private Long userId;

    private String fullName;

    private String email;

    private String phone;

    private String occupation;

    private String nationalId;

    private String emergencyContactName;

    private String emergencyContactPhone;
}
