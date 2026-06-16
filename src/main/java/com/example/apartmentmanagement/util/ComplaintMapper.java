package com.example.apartmentmanagement.util;

import com.example.apartmentmanagement.dto.complaint.ComplaintResponseDTO;
import com.example.apartmentmanagement.model.Complaint;

public class ComplaintMapper {

    public static ComplaintResponseDTO toDTO(Complaint c) {

        var assigned = c.getAssignedTo();

        return ComplaintResponseDTO.builder()
                .id(c.getId())
                .tenantId(c.getTenant().getId())
                .tenantName(
                        c.getTenant().getUser().getFirstName() + " " +
                                c.getTenant().getUser().getLastName()
                )
                .category(c.getCategory())
                .title(c.getTitle())
                .description(c.getDescription())
                .status(c.getStatus())
                .assignedToId(assigned != null ? assigned.getId() : null)
                .assignedToName(
                        assigned != null
                                ? assigned.getFirstName() + " " + assigned.getLastName()
                                : null
                )
                .resolutionNotes(c.getResolutionNotes())
                .createdAt(c.getCreatedAt())
                .updatedAt(c.getUpdatedAt())
                .build();
    }
}
