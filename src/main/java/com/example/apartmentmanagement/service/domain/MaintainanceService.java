package com.example.apartmentmanagement.service.domain;

import com.example.apartmentmanagement.dto.maintenance.MaintenanceAssignmentDTO;
import com.example.apartmentmanagement.dto.maintenance.MaintenanceRequestDTO;
import com.example.apartmentmanagement.dto.maintenance.MaintenanceResponseDTO;
import com.example.apartmentmanagement.dto.maintenance.MaintenanceUpdateDTO;
import com.example.apartmentmanagement.model.MaintenanceAssignment;
import com.example.apartmentmanagement.model.MaintenanceRequest;

import java.util.List;

public interface MaintainanceService {
    MaintenanceResponseDTO createRequest(MaintenanceRequestDTO dto);

    MaintenanceResponseDTO assignTechnician(MaintenanceAssignmentDTO dto);

    MaintenanceResponseDTO updateRequest(Long requestId,
                                         MaintenanceUpdateDTO dto);

    List<MaintenanceResponseDTO> getAllRequests();

    List<MaintenanceResponseDTO> getByTenant(Long tenantId);

    List<MaintenanceResponseDTO> getByStatus(
            MaintenanceRequest.MaintenanceStatus status);

}
