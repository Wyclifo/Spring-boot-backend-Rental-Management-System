package com.example.apartmentmanagement.repository;

import com.example.apartmentmanagement.model.Visitor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VisitorRepository extends JpaRepository<Visitor, Long> {
    long countByTenant_Id(Long tenantId);
}
