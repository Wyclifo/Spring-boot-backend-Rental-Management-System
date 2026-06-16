package com.example.apartmentmanagement.service.domain;

import com.example.apartmentmanagement.dto.AssignPermissionRequest;
import com.example.apartmentmanagement.dto.CreatePermissionRequest;
import com.example.apartmentmanagement.dto.CreateRoleRequest;
import com.example.apartmentmanagement.dto.RoleResponse;
import com.example.apartmentmanagement.model.Permission;

import java.util.List;

public interface RoleService {
    RoleResponse createRole(CreateRoleRequest request);

    Permission createPermission(
            CreatePermissionRequest request
    );

    RoleResponse assignPermissions(
            Long roleId,
            AssignPermissionRequest request
    );

    List<RoleResponse> getRoles();
}
