package com.example.apartmentmanagement.util;

import com.example.apartmentmanagement.dto.visitor.VisitorLogResponseDTO;
import com.example.apartmentmanagement.dto.visitor.VisitorResponseDTO;
import com.example.apartmentmanagement.model.Visitor;
import com.example.apartmentmanagement.model.VisitorLog;

public class VisitorMapper {
    public static VisitorResponseDTO toVisitorDTO(Visitor v) {
        return VisitorResponseDTO.builder()
                .id(v.getId())
                .visitorName(v.getVisitorName())
                .phone(v.getPhone())
                .nationalId(v.getNationalId())
                .purpose(v.getPurpose())
                .createdAt(v.getCreatedAt())
                .build();
    }

    public static VisitorLogResponseDTO toVisitorLogDTO(VisitorLog log) {
        return VisitorLogResponseDTO.builder()
                .id(log.getId())
                .visitorId(log.getVisitor().getId())
                .tenantId(log.getTenant().getId())
                .approvedById(log.getApprovedBy() != null ? log.getApprovedBy().getId() : null)
                .checkIn(log.getCheckIn())
                .checkOut(log.getCheckOut())
                .status(log.getStatus().name())
                .build();
    }
}
