package com.example.apartmentmanagement.service;

import com.example.apartmentmanagement.dto.complaint.*;
import com.example.apartmentmanagement.model.Complaint;
import com.example.apartmentmanagement.model.Tenant;
import com.example.apartmentmanagement.model.User;
import com.example.apartmentmanagement.repository.ComplaintRepository;
import com.example.apartmentmanagement.repository.TenantRepository;
import com.example.apartmentmanagement.repository.UserRepository;
import com.example.apartmentmanagement.service.complaint.ComplaintWebSocketService;
import com.example.apartmentmanagement.service.domain.ComplaintService;
import com.example.apartmentmanagement.service.emailservice.EmailServiceImpl;
import com.example.apartmentmanagement.util.ComplaintMapper;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
@Transactional
public class ComplaintServiceImpl  implements ComplaintService {
    private final ComplaintRepository complaintRepo;
    private final TenantRepository tenantRepo;
    private final UserRepository userRepo;
    private final EmailServiceImpl emailService;
    private final ComplaintWebSocketService wsService;

    // =========================
    // CREATE COMPLAINT
    // =========================
    @Override
    public ComplaintResponseDTO submitComplaint(ComplaintRequestDTO dto) {

        Tenant tenant = tenantRepo.findById(dto.getTenantId())
                .orElseThrow(() -> new RuntimeException("Tenant not found"));

        Complaint complaint = Complaint.builder()
                .tenant(tenant)
                .category(dto.getCategory())
                .title(dto.getTitle())
                .description(dto.getDescription())
                .status(Complaint.ComplaintStatus.OPEN)
                .build();


        Complaint saved = complaintRepo.save(complaint);
        ComplaintEventDTO event = ComplaintEventDTO.builder()
                .complaintId(saved.getId())
                .title(saved.getTitle())
                .status(saved.getStatus().name())
                .tenantId(saved.getTenant().getId())
                .message("New complaint submitted")
                .build();

// ADMIN gets all complaints
        wsService.sendToAdmin(event);

// TENANT gets own update
        wsService.sendToTenant(saved.getTenant().getId(), event);
        return ComplaintMapper.toDTO(saved);
    }

    // =========================
    // ASSIGN COMPLAINT
    // =========================
    @Override
    public ComplaintResponseDTO assignComplaint(ComplaintAssignmentDTO dto) {

        Complaint complaint = complaintRepo.findById(dto.getComplaintId())
                .orElseThrow(() -> new RuntimeException("Complaint not found"));

        User staff = userRepo.findById(dto.getAssignedTo())
                .orElseThrow(() -> new RuntimeException("User not found"));

        validateTransition(
                complaint.getStatus(),
                Complaint.ComplaintStatus.ASSIGNED
        );

        complaint.setAssignedTo(staff);
        complaint.setStatus(Complaint.ComplaintStatus.ASSIGNED);

        Complaint saved = complaintRepo.save(complaint);

        // =========================
        // EMAIL NOTIFICATION
        // =========================
        String email = staff.getEmail(); // ensure User has email field

        String subject = "New Complaint Assigned: #" + saved.getId();

        String body =
                "Hello " + staff.getFirstName() + ",\n\n" +
                        "You have been assigned a new complaint.\n\n" +
                        "Title: " + saved.getTitle() + "\n" +
                        "Category: " + saved.getCategory() + "\n" +
                        "Description: " + saved.getDescription() + "\n\n" +
                        "Please log in to the system to take action.\n\n" +
                        "Regards,\nApartment Management System";

        emailService.sendComplaintEmail(email, subject, body);

        ComplaintEventDTO event = ComplaintEventDTO.builder()
                .complaintId(saved.getId())
                .title(saved.getTitle())
                .status("ASSIGNED")
                .tenantId(saved.getTenant().getId())
                .message("Complaint assigned to staff")
                .build();

        wsService.sendToAdmin(event);
        wsService.sendToTenant(saved.getTenant().getId(), event);
        return ComplaintMapper.toDTO(saved);
    }

    // =========================
    // UPDATE COMPLAINT
    // =========================
    @Override
    public ComplaintResponseDTO updateComplaint(Long id, ComplaintUpdateDTO dto) {

        Complaint complaint = complaintRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Complaint not found"));

        boolean statusChanged = false;
        if (dto.getStatus() != null) {
            validateTransition(complaint.getStatus(), dto.getStatus());
            complaint.setStatus(dto.getStatus());
            statusChanged = true;
        }

        if (dto.getResolutionNotes() != null) {
            complaint.setResolutionNotes(dto.getResolutionNotes());
        }
        Complaint updated = complaintRepo.save(complaint);
        ComplaintResponseDTO response = ComplaintMapper.toDTO(updated);

        ComplaintEventDTO event = ComplaintEventDTO.builder()
                .complaintId(updated.getId())
                .tenantId(updated.getTenant().getId())
                .title(updated.getTitle())
                .status(updated.getStatus().name())
                .message("Complaint updated: " + updated.getStatus())
                .build();

        // broadcast to admin
        wsService.sendToAdmin(event);

        // send to tenant
        wsService.sendToTenant(updated.getTenant().getId(), event);

        // OPTIONAL: extra event only if status changed
        if (statusChanged) {
            wsService.sendToTenant(updated.getTenant().getId(),
                    ComplaintEventDTO.builder()
                            .complaintId(updated.getId())
                            .tenantId(updated.getTenant().getId())
                            .status(updated.getStatus().name())
                            .message("Status changed to " + updated.getStatus())
                            .build()
            );
        }
        return response;
    }

    // =========================
    // GETTERS
    // =========================
    @Override
    public List<ComplaintResponseDTO> getAll() {
        return complaintRepo.findAll()
                .stream()
                .map(ComplaintMapper::toDTO)
                .toList();
    }

    @Override
    public List<ComplaintResponseDTO> getByTenant(Long tenantId) {
        return complaintRepo.findByTenantId(tenantId)
                .stream()
                .map(ComplaintMapper::toDTO)
                .toList();
    }

    @Override
    public List<ComplaintResponseDTO> getByStatus(Complaint.ComplaintStatus status) {

        return complaintRepo.findByStatus(status)
                .stream()
                .map(ComplaintMapper::toDTO)
                .toList();
    }

    @Override
    public ComplaintResponseDTO getById(Long id) {
        Complaint complaint = complaintRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Complaint not found"));

        return ComplaintMapper.toDTO(complaint);
    }

    // =========================
    // STATUS FLOW
    // =========================
    private void validateTransition(
            Complaint.ComplaintStatus current,
            Complaint.ComplaintStatus next
    ) {
        switch (current) {

            case OPEN -> {
                if (next != Complaint.ComplaintStatus.ASSIGNED) {
                    throw new RuntimeException("OPEN → ASSIGNED only");
                }
            }

            case ASSIGNED -> {
                if (next != Complaint.ComplaintStatus.IN_PROGRESS) {
                    throw new RuntimeException("ASSIGNED → IN_PROGRESS only");
                }
            }

            case IN_PROGRESS -> {
                if (next != Complaint.ComplaintStatus.RESOLVED) {
                    throw new RuntimeException("IN_PROGRESS → RESOLVED only");
                }
            }

            case RESOLVED -> {
                if (next != Complaint.ComplaintStatus.CLOSED) {
                    throw new RuntimeException("RESOLVED → CLOSED only");
                }
            }

            case CLOSED -> throw new RuntimeException("Complaint already closed");
        }
    }
}
