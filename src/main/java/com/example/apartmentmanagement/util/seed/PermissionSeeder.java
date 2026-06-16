package com.example.apartmentmanagement.util;

import com.example.apartmentmanagement.model.Permission;
import com.example.apartmentmanagement.repository.PermissionRepository;
import org.jspecify.annotations.NonNull;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
@Order(1)
@Component

public class PermissionSeeder implements CommandLineRunner {
    private final PermissionRepository permissionRepository;

    public PermissionSeeder(PermissionRepository permissionRepository) {
        this.permissionRepository = permissionRepository;
    }

    @Override
    public void run(String @NonNull ... args) {

        createPermission(
                "USER_CREATE",
                "Create system users"
        );

        createPermission(
                "USER_UPDATE",
                "Update system users"
        );

        createPermission(
                "USER_DEACTIVATE",
                "Deactivate system users"
        );


        createPermission(
                "PERMISSION_VIEW",
                "View permissions"
        );


        createPermission(
                "ROLE_ASSIGN",
                "Assign role to a user"
        );

        createPermission(
                "ROLE_VIEW_USER",
                "Assign role to a user"
        );


        createPermission(
                "ROLE_VIEW_ALL_USERS",
                "View all users"
        );

        createPermission(
                "ROLE_CREATE",
                "Create system roles"
        );

        createPermission(
                "PERMISSION_ASSIGN",
                "Assign permission to a role"
        );

        createPermission(
                "ROLE_VIEW",
                "View all roles"
        );

        createPermission(
                "PERMISSION_VIEW_ID",
                "View specific permission"

        );
        createPermission(
                "BLOCK_CREATE",
                "Create system blocks"
        );

        createPermission(
                "BLOCK_VIEW",
                "View blocks"
        );
        createPermission(
                "BLOCK_VIEW_BLOCK_ID",
                "View block ID"
        );

        createPermission(
                "BLOCK_DELETE",
                "Delete system blocks"
        );
        createPermission(
                "UNIT_CREATE",
                "Create system units"
        );
        createPermission(
                "UNIT_VIEW",
                "View units"

        );
        createPermission(
                "UNIT_VIEW_VACANT",
                "View vacant units"
        );
        createPermission(
                "UNIT_VIEW_OCCUPIED",
                "View occupied units"
        );
        createPermission(
                "UNIT_VIEW_MAINTAINANCE",
                "View maintenance units"
        );
        createPermission(
                "UNIT_UPDATE_STATUS",
                "Update system units"
        );
        createPermission(
                "UNIT_GET_STATUS",
                "Get system units"
        );
        createPermission(
                "REGISTER_TENANT",
                "Register system tenants"
        );
        createPermission(
                "GET_TENANT_BY_ID",
                "Get system tenants by id"
        );
        createPermission(
                "GET_ALL_TENANTS",
                "Get system tenants"
        );
        createPermission(
                "UPDATE_TENANT",
                "Update system tenants"
        );
        createPermission(
                "DELETE_TENANT",
                "Delete system tenants"
        );
        createPermission(
                "CREATE_LEASE",
                "Create system leases"
        );
        createPermission(
                "TRANSFER_TENANT",
                "Transfer system leases"
        );
        createPermission(
                "CREATE_LEASE",
                "Create system leases"
        );
        createPermission(
                "GET_LEASE_BY_ID",
                "Get system leases by id"

        );
        createPermission(
                "GET_ALL_LEASES",
                "Get system leases"
        );
        createPermission(
                "TERMINATE_LEASE",
                "Terminate system leases"
        );
    }


    private void createPermission(
            String name,
            String description
    ) {

        if (!permissionRepository.existsByName(name)) {

            Permission permission =
                    new Permission();

            permission.setName(name);
            permission.setDescription(description);

            permissionRepository.save(permission);

            System.out.println(
                    "Permission Created: " + name
            );
        }
    }
}
