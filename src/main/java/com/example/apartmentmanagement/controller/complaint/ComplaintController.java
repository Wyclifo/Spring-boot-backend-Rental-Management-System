package com.example.apartmentmanagement.controller.complaint;

import com.example.apartmentmanagement.dto.complaint.ComplaintAssignmentDTO;
import com.example.apartmentmanagement.dto.complaint.ComplaintRequestDTO;
import com.example.apartmentmanagement.dto.complaint.ComplaintResponseDTO;
import com.example.apartmentmanagement.dto.complaint.ComplaintUpdateDTO;
import com.example.apartmentmanagement.model.Complaint;
import com.example.apartmentmanagement.service.ComplaintServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/complaints")
@RequiredArgsConstructor
public class ComplaintController {
    private final ComplaintServiceImpl service;

    // Submit complaint
    @PreAuthorize("hasAuthority('COMPLAINT_SUBMIT')")
    @PostMapping
    public ResponseEntity<ComplaintResponseDTO> submit(
            @RequestBody ComplaintRequestDTO dto) {
        return ResponseEntity.ok(service.submitComplaint(dto));
    }

    // Assign complaint
    @PreAuthorize("hasAuthority('COMPLAINT_ASSIGN')")
    @PostMapping("/assign")
    public ResponseEntity<ComplaintResponseDTO> assign(
            @RequestBody ComplaintAssignmentDTO dto) {
        return ResponseEntity.ok(service.assignComplaint(dto));
    }

    // Update complaint
    @PreAuthorize("hasAuthority('COMPLAINT_UPDATE')")
    @PutMapping("/{id}")
    public ResponseEntity<ComplaintResponseDTO> update(
            @PathVariable Long id,
            @RequestBody ComplaintUpdateDTO dto) {
        return ResponseEntity.ok(service.updateComplaint(id, dto));
    }

    // Get all
    @PreAuthorize("hasAuthority('COMPLAINT_VIEW_ALL')")
    @GetMapping
    public ResponseEntity<List<ComplaintResponseDTO>> all() {
        return ResponseEntity.ok(service.getAll());
    }

    // Get by id
    @PreAuthorize("hasAuthority('COMPLAINT_VIEW_SINGLE')")
    @GetMapping("/{id}")
    public ResponseEntity<ComplaintResponseDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    // By tenant
    @PreAuthorize("hasAuthority('COMPLAINT_VIEW_TENANT')")
    @GetMapping("/tenant/{tenantId}")
    public ResponseEntity<List<ComplaintResponseDTO>> byTenant(
            @PathVariable Long tenantId) {
        return ResponseEntity.ok(service.getByTenant(tenantId));
    }

    // By status
    @PreAuthorize("hasAuthority('COMPLAINT_VIEW_STATUS')")
    @GetMapping("/status/{status}")
    public ResponseEntity<List<ComplaintResponseDTO>> byStatus(
            @PathVariable Complaint.ComplaintStatus status) {
        return ResponseEntity.ok(service.getByStatus(status));
    }

}
