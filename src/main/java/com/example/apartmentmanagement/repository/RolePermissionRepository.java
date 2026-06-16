package com.example.apartmentmanagement.repository;

import com.example.apartmentmanagement.model.Permission;
import com.example.apartmentmanagement.model.Role;
import com.example.apartmentmanagement.model.RolePermission;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RolePermissionRepository  extends JpaRepository<RolePermission, Long> {
    boolean existsByRoleAndPermission(
            Role role,
            Permission permission
    );

}
