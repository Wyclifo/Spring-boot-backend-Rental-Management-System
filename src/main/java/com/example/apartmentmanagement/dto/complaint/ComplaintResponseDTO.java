package com.example.apartmentmanagement.dto.complaint;

import com.example.apartmentmanagement.model.Complaint;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class ComplaintResponseDTO {
    private Long id;

    private Long tenantId;

    private String tenantName;

    private Complaint.ComplaintCategory category;

    private String title;

    private String description;

    private Complaint.ComplaintStatus status;

    private Long assignedToId;

    private String assignedToName;

    private String resolutionNotes;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
