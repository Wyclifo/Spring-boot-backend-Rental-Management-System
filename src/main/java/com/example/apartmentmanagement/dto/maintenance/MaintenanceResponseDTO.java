package com.example.apartmentmanagement.dto.maintenance;

import com.example.apartmentmanagement.model.MaintenanceRequest;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
public class MaintenanceResponseDTO {
    private Long id;

    private Long tenantId;
    private String tenantName;

    private Long unitId;
    private String unitNumber;

    private String title;
    private String description;

    private MaintenanceRequest.Priority priority;
    private MaintenanceRequest.MaintenanceStatus status;

    private BigDecimal laborCost;
    private BigDecimal materialCost;
    private BigDecimal totalCost;

    private LocalDateTime createdAt;

    private Long technicianId;
    private String technicianName;

    private LocalDateTime assignedDate;
    private LocalDateTime completionDate;
}
