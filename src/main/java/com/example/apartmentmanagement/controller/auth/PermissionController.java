package com.example.apartmentmanagement.controller.auth;

import com.example.apartmentmanagement.dto.PermissionResponse;
import com.example.apartmentmanagement.service.domain.PermissionService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@RestController
@RequestMapping("/api/permissions")

public class PermissionController {
    private final PermissionService permissionService;

    public PermissionController(PermissionService permissionService) {
        this.permissionService = permissionService;
    }

    @PreAuthorize("hasAuthority('PERMISSION_VIEW')")
    @GetMapping
    public List<PermissionResponse> getAllPermissions() {
        return permissionService.getAllPermissions();
    }


    @PreAuthorize("hasAuthority('PERMISSION_VIEW_ID')")
    @GetMapping("/{id}")
    public PermissionResponse getPermission(
            @PathVariable Long id
    ) {
        return permissionService.getPermission(id);
    }
}
