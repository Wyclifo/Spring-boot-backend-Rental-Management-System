package com.example.apartmentmanagement.repository;

import com.example.apartmentmanagement.model.MaintenanceRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface MaintenanceRequestRepository extends JpaRepository<MaintenanceRequest, Long> {
    List<MaintenanceRequest> findByTenantId(Long tenantId);
    List<MaintenanceRequest> findByStatus(MaintenanceRequest.MaintenanceStatus status);
    @Modifying
    @Transactional
    void deleteAllByTenant_Id(Long tenantId);
}
