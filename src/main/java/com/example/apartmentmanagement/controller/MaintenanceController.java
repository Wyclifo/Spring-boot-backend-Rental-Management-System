package com.example.apartmentmanagement.controller;
import com.example.apartmentmanagement.dto.maintenance.MaintenanceAssignmentDTO;
import com.example.apartmentmanagement.dto.maintenance.MaintenanceRequestDTO;
import com.example.apartmentmanagement.dto.maintenance.MaintenanceResponseDTO;
import com.example.apartmentmanagement.dto.maintenance.MaintenanceUpdateDTO;
import com.example.apartmentmanagement.model.MaintenanceAssignment;
import com.example.apartmentmanagement.model.MaintenanceRequest;
import com.example.apartmentmanagement.service.MaintenanceServiceImpl;
import com.example.apartmentmanagement.service.domain.MaintainanceService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/maintenance")
@RequiredArgsConstructor
public class MaintenanceController {
    private final MaintainanceService service;

    // =========================
    // Create Maintenance Request
    // =========================
    @PreAuthorize("hasAuthority('MAINTENANCE_CREATE')")
    @PostMapping("/request")
    public ResponseEntity<MaintenanceResponseDTO> create(
            @RequestBody MaintenanceRequestDTO dto) {

        MaintenanceResponseDTO response = service.createRequest(dto);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // =========================
    // Assign Technician
    // =========================
    @PreAuthorize("hasAuthority('MAINTENANCE_ASSIGN')")
    @PostMapping("/assign")
    public ResponseEntity<MaintenanceResponseDTO> assign(
            @RequestBody MaintenanceAssignmentDTO dto) {

        MaintenanceResponseDTO response = service.assignTechnician(dto);

        return ResponseEntity.ok(response);
    }

    // =========================
    // Update Request
    // =========================
    @PreAuthorize("hasAuthority('MAINTENANCE_UPDATE')")
    @PutMapping("/update/{id}")
    public ResponseEntity<MaintenanceResponseDTO> update(
            @PathVariable Long id,
            @RequestBody MaintenanceUpdateDTO dto) {

        MaintenanceResponseDTO response = service.updateRequest(id, dto);

        return ResponseEntity.ok(response);
    }

    // =========================
    // Get All Requests
    // =========================
    @PreAuthorize("hasAuthority('MAINTENANCE_VIEW_ALL')")
    @GetMapping
    public ResponseEntity<List<MaintenanceResponseDTO>> all() {

        return ResponseEntity.ok(service.getAllRequests());
    }

    // =========================
    // Get Requests By Tenant
    // =========================
    @PreAuthorize("hasAuthority('MAINTENANCE_VIEW_TENANT')")
    @GetMapping("/tenant/{tenantId}")
    public ResponseEntity<List<MaintenanceResponseDTO>> byTenant(
            @PathVariable Long tenantId) {

        return ResponseEntity.ok(service.getByTenant(tenantId));
    }

    // =========================
    // Get Requests By Status
    // =========================
    @PreAuthorize("hasAuthority('MAINTENANCE_VIEW_STATUS')")
    @GetMapping("/status/{status}")
    public ResponseEntity<List<MaintenanceResponseDTO>> byStatus(
            @PathVariable MaintenanceRequest.MaintenanceStatus status) {

        return ResponseEntity.ok(service.getByStatus(status));
    }
}
