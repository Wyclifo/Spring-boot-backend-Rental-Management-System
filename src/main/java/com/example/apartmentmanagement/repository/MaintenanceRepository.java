package com.example.apartmentmanagement.repository;
import com.example.apartmentmanagement.model.MaintenanceRequest;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MaintenanceRepository extends JpaRepository<MaintenanceRequest, Long> {

    int countByTenantId(Long tenantId);
}
