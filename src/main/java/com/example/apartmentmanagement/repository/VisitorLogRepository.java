package com.example.apartmentmanagement.repository;

import com.example.apartmentmanagement.model.VisitorLog;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface VisitorLogRepository extends JpaRepository<VisitorLog, Long> {
    List<VisitorLog> findByTenantId(Long tenantId);

    List<VisitorLog> findByVisitorId(Long visitorId);
    @Transactional
    void deleteByTenantId(Long tenantId);
}
