package com.example.apartmentmanagement.service;

import com.example.apartmentmanagement.dto.AssignPermissionRequest;
import com.example.apartmentmanagement.dto.CreatePermissionRequest;
import com.example.apartmentmanagement.dto.CreateRoleRequest;
import com.example.apartmentmanagement.dto.RoleResponse;
import com.example.apartmentmanagement.model.Permission;
import com.example.apartmentmanagement.model.Role;
import com.example.apartmentmanagement.model.RolePermission;
import com.example.apartmentmanagement.repository.PermissionRepository;
import com.example.apartmentmanagement.repository.RolePermissionRepository;
import com.example.apartmentmanagement.repository.RoleRepository;
import com.example.apartmentmanagement.service.domain.RoleService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoleServiceImplementation implements RoleService {
    private final RoleRepository roleRepository;

    private final PermissionRepository permissionRepository;

    private final RolePermissionRepository rolePermissionRepository;
    public RoleServiceImplementation(RoleRepository roleRepository, PermissionRepository permissionRepository, RolePermissionRepository rolePermissionRepository) {

        this.permissionRepository = permissionRepository;
        this.rolePermissionRepository = rolePermissionRepository;
        this.roleRepository = roleRepository;

    }
    @Override
    public RoleResponse createRole(
            CreateRoleRequest request
    ) {

        Role role = new Role();

        role.setName(request.getName());
        role.setDescription(request.getDescription());

        roleRepository.save(role);

        return map(role);
    }

    @Override
    public Permission createPermission(
            CreatePermissionRequest request
    ) {

        Permission permission = new Permission();

        permission.setName(request.getName());
        permission.setDescription(
                request.getDescription()
        );

        return permissionRepository.save(permission);
    }



    @Override
    public RoleResponse assignPermissions(
            Long roleId,
            AssignPermissionRequest request
    ) {

        Role role = roleRepository.findById(roleId)
                .orElseThrow(
                        () -> new RuntimeException("Role not found")
                );

        for (Long permissionId : request.getPermissionIds()) {

            Permission permission =
                    permissionRepository.findById(permissionId)
                            .orElseThrow(
                                    () -> new RuntimeException("Permission not found")
                            );

            RolePermission rolePermission =
                    new RolePermission();

            rolePermission.setRole(role);
            rolePermission.setPermission(permission);

            rolePermissionRepository.save(rolePermission);
        }

        return map(role);
    }

    @Override
    public List<RoleResponse> getRoles() {

        return roleRepository.findAll()
                .stream()
                .map(this::map)
                .toList();
    }

    private RoleResponse map(Role role) {

        List<String> permissions =
                role.getRolePermissions()
                        .stream()
                        .map(rp ->
                                rp.getPermission().getName()
                        )
                        .toList();

        return RoleResponse.builder()
                .id(role.getId())
                .name(role.getName())
                .description(role.getDescription())
                .permissions(permissions)
                .build();
    }
}
