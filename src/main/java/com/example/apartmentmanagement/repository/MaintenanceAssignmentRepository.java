package com.example.apartmentmanagement.repository;

import com.example.apartmentmanagement.model.MaintenanceAssignment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface MaintenanceAssignmentRepository  extends JpaRepository<MaintenanceAssignment, Long> {
    Optional<MaintenanceAssignment> findByMaintenanceRequestId(Long requestId);
}
