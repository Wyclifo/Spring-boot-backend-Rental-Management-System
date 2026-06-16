package com.example.apartmentmanagement.dto.complaint;

import lombok.Data;

@Data
public class ComplaintAssignmentDTO {
    private Long complaintId;

    private Long assignedTo;
}
