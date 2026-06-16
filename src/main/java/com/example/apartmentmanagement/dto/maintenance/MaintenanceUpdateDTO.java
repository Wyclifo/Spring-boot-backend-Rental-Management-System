package com.example.apartmentmanagement.dto.maintenance;

import com.example.apartmentmanagement.model.MaintenanceRequest;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class MaintenanceUpdateDTO {
    private MaintenanceRequest.MaintenanceStatus status;

    // Cost tracking
    private BigDecimal laborCost;
    private BigDecimal materialCost;
}
