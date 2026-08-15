package com.example.apartmentmanagement.controller.auth;

import com.example.apartmentmanagement.dto.AssignPermissionRequest;
import com.example.apartmentmanagement.dto.CreatePermissionRequest;
import com.example.apartmentmanagement.dto.CreateRoleRequest;
import com.example.apartmentmanagement.dto.RoleResponse;
import com.example.apartmentmanagement.model.Permission;
import com.example.apartmentmanagement.service.domain.RoleService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/roles")
public class RoleController {
    private final RoleService roleService;
    public RoleController(RoleService roleService) {
        this.roleService = roleService;
    }

    @PreAuthorize("hasAuthority('ROLE_CREATE')")
    @PostMapping
    public RoleResponse createRole(
            @RequestBody CreateRoleRequest request
    ) {
        return roleService.createRole(request);
    }

    @PostMapping("/permissions")
    public Permission createPermission(
            @RequestBody CreatePermissionRequest request
    ) {
        return roleService.createPermission(request);
    }

    @PreAuthorize("hasAuthority('PERMISSION_ASSIGN')")
    @PutMapping("/{roleId}/permissions")
    public RoleResponse assignPermissions(
            @PathVariable Long roleId,
            @RequestBody AssignPermissionRequest request
    ) {
        return roleService.assignPermissions(
                roleId,
                request
        );
    }

    @PreAuthorize("hasAuthority('ROLE_VIEW')")
    @GetMapping
    public List<RoleResponse> getRoles() {
        return roleService.getRoles();
    }
}
