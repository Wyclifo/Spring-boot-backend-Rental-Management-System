package com.example.apartmentmanagement.service.domain;

import com.example.apartmentmanagement.dto.visitor.*;

import java.util.List;

public interface VisitorService {
    VisitorResponseDTO registerVisitor(VisitorRequestDTO dto);

    VisitorLogResponseDTO checkIn(VisitorLogRequestDTO dto);

    VisitorLogResponseDTO approveVisitor(Long logId, Long approvedById);

    VisitorLogResponseDTO denyVisitor(Long logId, Long approvedById);

    VisitorLogResponseDTO checkOut(CheckOutDTO dto);

    List<VisitorLogResponseDTO> getVisitorHistory(Long visitorId);
    byte[] generateVisitorQr(Long logId);
    VisitorLogResponseDTO checkInByQr(Long logId);
}
