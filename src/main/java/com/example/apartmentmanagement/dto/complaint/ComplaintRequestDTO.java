package com.example.apartmentmanagement.dto.complaint;

import com.example.apartmentmanagement.model.Complaint;
import lombok.Data;

@Data
public class ComplaintRequestDTO {
    private Long tenantId;

    private Complaint.ComplaintCategory category;

    private String title;

    private String description;
}
