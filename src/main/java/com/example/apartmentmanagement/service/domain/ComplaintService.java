package com.example.apartmentmanagement.service.domain;

import com.example.apartmentmanagement.dto.complaint.ComplaintAssignmentDTO;
import com.example.apartmentmanagement.dto.complaint.ComplaintRequestDTO;
import com.example.apartmentmanagement.dto.complaint.ComplaintResponseDTO;
import com.example.apartmentmanagement.dto.complaint.ComplaintUpdateDTO;
import com.example.apartmentmanagement.model.Complaint;

import java.util.List;

public interface ComplaintService {
    ComplaintResponseDTO submitComplaint(ComplaintRequestDTO dto);

    ComplaintResponseDTO assignComplaint(ComplaintAssignmentDTO dto);

    ComplaintResponseDTO updateComplaint(Long id, ComplaintUpdateDTO dto);

    List<ComplaintResponseDTO> getAll();

    List<ComplaintResponseDTO> getByTenant(Long tenantId);

    List<ComplaintResponseDTO> getByStatus(Complaint.ComplaintStatus status);

    ComplaintResponseDTO getById(Long id);
}
