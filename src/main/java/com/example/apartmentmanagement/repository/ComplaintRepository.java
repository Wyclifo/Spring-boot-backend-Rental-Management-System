package com.example.apartmentmanagement.repository;
import com.example.apartmentmanagement.model.Complaint;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ComplaintRepository  extends JpaRepository<Complaint, Long> {
    List<Complaint> findByTenantId(Long tenantId);

    List<Complaint> findByStatus(Complaint.ComplaintStatus status);


    long countByStatus(Complaint.ComplaintStatus status);
    void deleteAllByTenant_Id(Long tenantId);
}
