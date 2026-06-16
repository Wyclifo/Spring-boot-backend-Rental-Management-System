package com.example.apartmentmanagement.dto.complaint;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ComplaintEventDTO {
    private Long complaintId;
    private String title;
    private String status;
    private String message;
    private Long tenantId;
}
