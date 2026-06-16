package com.example.apartmentmanagement.util;

import com.example.apartmentmanagement.dto.tenant.TenantResponseDto;
import com.example.apartmentmanagement.model.Tenant;
import com.example.apartmentmanagement.model.User;

public class TenantMapper {
    public static TenantResponseDto toResponse(Tenant tenant) {

        if (tenant == null) {
            return null;
        }

        User user = tenant.getUser();

        String fullName = null;
        String email = null;
        String phone = null;

        if (user != null) {
            fullName = user.getFirstName() + " " + user.getLastName();
            email = user.getEmail();
            phone = user.getPhone(); // adjust if your User entity uses different field name
        }

        return TenantResponseDto.builder()
                .id(tenant.getId())
                .userId(user != null ? user.getId() : null)
                .fullName(fullName)
                .email(email)
                .phone(phone)
                .occupation(tenant.getOccupation())
                .nationalId(tenant.getNationalId())
                .emergencyContactName(tenant.getEmergencyContactName())
                .emergencyContactPhone(tenant.getEmergencyContactPhone())
                .build();
    }
}
