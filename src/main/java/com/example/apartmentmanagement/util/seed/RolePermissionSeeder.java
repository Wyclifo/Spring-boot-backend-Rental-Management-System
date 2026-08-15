package com.example.apartmentmanagement.util.seed;

import com.example.apartmentmanagement.model.Permission;
import com.example.apartmentmanagement.model.Role;
import com.example.apartmentmanagement.model.RolePermission;
import com.example.apartmentmanagement.repository.PermissionRepository;
import com.example.apartmentmanagement.repository.RolePermissionRepository;
import com.example.apartmentmanagement.repository.RoleRepository;
import org.jspecify.annotations.NonNull;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.List;
@Order(3)
@Component
public class RolePermissionSeeder implements CommandLineRunner {
    private final RoleRepository roleRepository;
    private final PermissionRepository permissionRepository;
    private final RolePermissionRepository rolePermissionRepository;

    public RolePermissionSeeder(
            RoleRepository roleRepository,
            PermissionRepository permissionRepository,
            RolePermissionRepository rolePermissionRepository
    ) {
        this.roleRepository = roleRepository;
        this.permissionRepository = permissionRepository;
        this.rolePermissionRepository = rolePermissionRepository;
    }

    @Override
    public void run(String @NonNull ... args) {

        // SUPERADMIN specific permissions
//        assign("SUPERADMIN", "CREATE_USER");
//        assign("SUPERADMIN", "UPDATE_USER");
//        assign("SUPERADMIN", "DELETE_USER");
//        assign("SUPERADMIN", "VIEW_USER");

        // ADMIN permissions
//        assign("ADMIN", "CREATE_USER");
//        assign("ADMIN", "UPDATE_USER");
//        assign("ADMIN", "DELETE_USER");
//        assign("ADMIN", "VIEW_USER");

        // Give SUPERADMIN every permission automatically
        assignAllPermissionsToSuperAdmin();
    }

    private void assign(
            String roleName,
            String permissionName
    ) {

        Role role = roleRepository
                .findByName(roleName)
                .orElseThrow();

        Permission permission = permissionRepository
                .findByName(permissionName)
                .orElseThrow();

        boolean exists =
                rolePermissionRepository
                        .existsByRoleAndPermission(
                                role,
                                permission
                        );

        if (!exists) {

            RolePermission rp = new RolePermission();

            rp.setRole(role);
            rp.setPermission(permission);

            rolePermissionRepository.save(rp);
        }
    }

    private void assignAllPermissionsToSuperAdmin() {

        Role superAdmin = roleRepository
                .findByName("SUPERADMIN")
                .orElseThrow();

        List<Permission> permissions =
                permissionRepository.findAll();

        for (Permission permission : permissions) {

            boolean exists =
                    rolePermissionRepository
                            .existsByRoleAndPermission(
                                    superAdmin,
                                    permission
                            );

            if (!exists) {

                RolePermission rp =
                        new RolePermission();

                rp.setRole(superAdmin);
                rp.setPermission(permission);

                rolePermissionRepository.save(rp);
            }
        }
    }
}
