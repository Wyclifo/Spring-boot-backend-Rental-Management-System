package com.example.apartmentmanagement.util.seed;

import com.example.apartmentmanagement.model.Role;
import com.example.apartmentmanagement.repository.RoleRepository;
import org.jspecify.annotations.NonNull;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
@Order(2)
@Component

public class RoleSeeder implements CommandLineRunner {
    private final RoleRepository roleRepository;

    public RoleSeeder(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    @Override
    public void run(String @NonNull ... args) {
        createRole("SUPERADMIN", "Super System Administrator");
        createRole("ADMIN", "System Administrator");

        createRole("MANAGER", "Property Manager");

        createRole("ACCOUNTANT", "Finance Officer");

        createRole("TENANT", "Property Tenant");
    }

    private void createRole(
            String name,
            String description
    ) {

        if (!roleRepository.existsByName(name)) {

            Role role = new Role();

            role.setName(name);

            role.setDescription(description);

            roleRepository.save(role);

            System.out.println(
                    "Role Created: " + name
            );
        }
    }
}
