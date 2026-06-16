package com.example.apartmentmanagement.service;

import com.example.apartmentmanagement.dto.PermissionResponse;
import com.example.apartmentmanagement.model.Permission;
import com.example.apartmentmanagement.repository.PermissionRepository;

import com.example.apartmentmanagement.service.domain.PermissionService;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class PermissionServiceImplementation  implements PermissionService {
    private final PermissionRepository permissionRepository;
    public PermissionServiceImplementation(PermissionRepository permissionRepository) {
        this.permissionRepository = permissionRepository;
    }

    @Override
    public List<PermissionResponse> getAllPermissions() {

        return permissionRepository.findAll()
                .stream()
                .map(this::map)
                .toList();
    }

    @Override
    public PermissionResponse getPermission(Long id) {

        Permission permission = permissionRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Permission not found"));

        return map(permission);
    }

    private PermissionResponse map(Permission permission) {

        return PermissionResponse.builder()
                .id(permission.getId())
                .name(permission.getName())
                .description(permission.getDescription())
                .build();
    }
}
