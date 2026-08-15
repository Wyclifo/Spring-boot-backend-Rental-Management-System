package com.example.apartmentmanagement.repository;

import com.example.apartmentmanagement.model.Lease;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

public interface LeaseRepository  extends JpaRepository<Lease, Long> {
    List<Lease> findByLeaseStatus(Lease.LeaseStatus status);

    Optional<Lease> findByTenantIdAndLeaseStatus(Long tenantId,
                                                 Lease.LeaseStatus status);

    Optional<Lease> findByUnitIdAndLeaseStatus(Long unitId,
                                               Lease.LeaseStatus status);

    Optional<Lease> findTopByTenantIdOrderByIdDesc(Long tenantId);
    @Transactional
    void deleteAllByTenant_Id(Long tenantId);
}
