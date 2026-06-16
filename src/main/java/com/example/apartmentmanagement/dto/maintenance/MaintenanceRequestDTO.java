package com.example.apartmentmanagement.dto.maintenance;
import com.example.apartmentmanagement.model.MaintenanceRequest;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class MaintenanceRequestDTO {
    private Long tenantId;
    private Long unitId;
    private String title;
    private String description;
    private MaintenanceRequest.Priority priority;
}
