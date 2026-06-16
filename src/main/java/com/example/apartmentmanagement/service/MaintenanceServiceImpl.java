package com.example.apartmentmanagement.service;

import com.example.apartmentmanagement.dto.maintenance.MaintenanceAssignmentDTO;
import com.example.apartmentmanagement.dto.maintenance.MaintenanceRequestDTO;
import com.example.apartmentmanagement.dto.maintenance.MaintenanceResponseDTO;
import com.example.apartmentmanagement.dto.maintenance.MaintenanceUpdateDTO;
import com.example.apartmentmanagement.model.*;
import com.example.apartmentmanagement.repository.*;
import com.example.apartmentmanagement.service.domain.MaintainanceService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MaintenanceServiceImpl implements MaintainanceService {

    private final MaintenanceRequestRepository requestRepo;
    private final MaintenanceAssignmentRepository assignmentRepo;
    private final UserRepository userRepo;
    private final TenantRepository tenantRepo;
    private final UnitRepository unitRepo;

    // =========================
    // CREATE REQUEST (Tenant)
    // =========================
    @Override
    public MaintenanceResponseDTO createRequest(MaintenanceRequestDTO dto) {

        Tenant tenant = tenantRepo.findById(dto.getTenantId())
                .orElseThrow(() -> new RuntimeException("Tenant not found"));

        Unit unit = unitRepo.findById(dto.getUnitId())
                .orElseThrow(() -> new RuntimeException("Unit not found"));

        MaintenanceRequest request = new MaintenanceRequest();
        request.setTenant(tenant);
        request.setUnit(unit);
        request.setTitle(dto.getTitle());
        request.setDescription(dto.getDescription());
        request.setPriority(dto.getPriority());

        request.setStatus(MaintenanceRequest.MaintenanceStatus.OPEN);

        MaintenanceRequest saved = requestRepo.save(request);

        return mapToResponse(saved);
    }

    // =========================
    // ASSIGN TECHNICIAN
    // =========================
    @Override
    public MaintenanceResponseDTO assignTechnician(MaintenanceAssignmentDTO dto) {

        MaintenanceRequest request = requestRepo.findById(dto.getRequestId())
                .orElseThrow(() -> new RuntimeException("Request not found"));

        User technician = userRepo.findById(dto.getTechnicianId())
                .orElseThrow(() -> new RuntimeException("Technician not found"));

        // enforce flow: OPEN → ASSIGNED
        validateStatusTransition(
                request.getStatus(),
                MaintenanceRequest.MaintenanceStatus.ASSIGNED
        );

        request.setStatus(MaintenanceRequest.MaintenanceStatus.ASSIGNED);
        requestRepo.save(request);

        MaintenanceAssignment assignment = new MaintenanceAssignment();
        assignment.setMaintenanceRequest(request);
        assignment.setTechnician(technician);

        assignmentRepo.save(assignment);

        return mapToResponse(request);
    }

    // =========================
    // UPDATE STATUS + COST
    // =========================
    @Override
    public MaintenanceResponseDTO updateRequest(Long requestId, MaintenanceUpdateDTO dto) {

        MaintenanceRequest request = requestRepo.findById(requestId)
                .orElseThrow(() -> new RuntimeException("Request not found"));

        // =========================
        // STATUS UPDATE WITH VALIDATION
        // =========================
        if (dto.getStatus() != null) {

            validateStatusTransition(request.getStatus(), dto.getStatus());

            request.setStatus(dto.getStatus());

            // mark completion time when finished
            if (dto.getStatus() == MaintenanceRequest.MaintenanceStatus.COMPLETED
                    || dto.getStatus() == MaintenanceRequest.MaintenanceStatus.CLOSED) {

                assignmentRepo.findByMaintenanceRequestId(requestId)
                        .ifPresent(a -> a.setCompletionDate(LocalDateTime.now()));
            }
        }

        // =========================
        // COST TRACKING (PERSISTED)
        // =========================
        if (dto.getLaborCost() != null) {
            request.setLaborCost(dto.getLaborCost());
        }

        if (dto.getMaterialCost() != null) {
            request.setMaterialCost(dto.getMaterialCost());
        }

        MaintenanceRequest updated = requestRepo.save(request);

        return mapToResponse(updated);
    }

    // =========================
    // GETTERS
    // =========================
    @Override
    public List<MaintenanceResponseDTO> getAllRequests() {
        return requestRepo.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public List<MaintenanceResponseDTO>getByTenant(Long tenantId) {
        return requestRepo.findByTenantId(tenantId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public List<MaintenanceResponseDTO> getByStatus(MaintenanceRequest.MaintenanceStatus status) {
        return requestRepo.findByStatus(status)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // =========================
    // STATUS FLOW ENFORCER
    // =========================

    private void validateStatusTransition(
            MaintenanceRequest.MaintenanceStatus current,
            MaintenanceRequest.MaintenanceStatus next
    ) {
        switch (current) {

            case OPEN -> {
                if (next != MaintenanceRequest.MaintenanceStatus.ASSIGNED) {
                    throw new RuntimeException("OPEN can only move to ASSIGNED");
                }
            }

            case ASSIGNED -> {
                if (next != MaintenanceRequest.MaintenanceStatus.IN_PROGRESS) {
                    throw new RuntimeException("ASSIGNED can only move to IN_PROGRESS");
                }
            }

            case IN_PROGRESS -> {
                if (next != MaintenanceRequest.MaintenanceStatus.COMPLETED
                        && next != MaintenanceRequest.MaintenanceStatus.FAILED) {
                    throw new RuntimeException("IN_PROGRESS can only move to COMPLETED or FAILED");
                }
            }

            case COMPLETED -> {
                if (next != MaintenanceRequest.MaintenanceStatus.CLOSED) {
                    throw new RuntimeException("COMPLETED can only move to CLOSED");
                }
            }

            case CLOSED, FAILED -> {
                throw new RuntimeException("Cannot change status after final state");
            }
        }
    }
    private MaintenanceResponseDTO mapToResponse(MaintenanceRequest request) {

        MaintenanceAssignment assignment = assignmentRepo
                .findByMaintenanceRequestId(request.getId())
                .orElse(null);

        BigDecimal labor = request.getLaborCost() == null
                ? BigDecimal.ZERO
                : request.getLaborCost();

        BigDecimal material = request.getMaterialCost() == null
                ? BigDecimal.ZERO
                : request.getMaterialCost();

        return MaintenanceResponseDTO.builder()
                .id(request.getId())

                .tenantId(request.getTenant().getId())
                .tenantName(
                        request.getTenant().getUser().getFirstName() + " "
                                + request.getTenant().getUser().getLastName()
                )

                .unitId(request.getUnit().getId())
                .unitNumber(request.getUnit().getUnitNumber())

                .title(request.getTitle())
                .description(request.getDescription())

                .priority(request.getPriority())
                .status(request.getStatus())

                .laborCost(labor)
                .materialCost(material)
                .totalCost(labor.add(material))

                .createdAt(request.getCreatedAt())

                .technicianId(
                        assignment == null ? null : assignment.getTechnician().getId()
                )

                .technicianName(
                        assignment == null
                                ? null
                                : assignment.getTechnician().getFirstName()
                )

                .assignedDate(
                        assignment == null ? null : assignment.getAssignedDate()
                )

                .completionDate(
                        assignment == null ? null : assignment.getCompletionDate()
                )

                .build();
    }
}
