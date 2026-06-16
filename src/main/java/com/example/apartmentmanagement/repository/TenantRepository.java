package com.example.apartmentmanagement.repository;

import com.example.apartmentmanagement.model.Tenant;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TenantRepository extends JpaRepository<Tenant, Long> {

    Optional<Tenant> findByNationalId(String nationalId);

    Optional<Tenant> findByUserId(Long userId);

    boolean existsByNationalId(String nationalId);
}
