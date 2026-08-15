package com.example.apartmentmanagement.repository;
import com.example.apartmentmanagement.model.MaintenanceRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

public interface MaintenanceRepository extends JpaRepository<MaintenanceRequest, Long> {

    int countByTenantId(Long tenantId);
    @Transactional
    void deleteByTenantId(Long tenantId);
    void deleteAllByTenant_Id(Long tenantId);
}
