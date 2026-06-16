package com.example.apartmentmanagement.service.domain;

import com.example.apartmentmanagement.dto.PermissionResponse;

import java.util.List;

public interface PermissionService {
    List<PermissionResponse> getAllPermissions();

    PermissionResponse getPermission(Long id);
}
