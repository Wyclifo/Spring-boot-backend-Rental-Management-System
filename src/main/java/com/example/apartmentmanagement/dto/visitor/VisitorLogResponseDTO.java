package com.example.apartmentmanagement.dto.visitor;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VisitorLogResponseDTO {
    private Long id;
    private Long visitorId;
    private Long tenantId;
    private Long approvedById;
    private LocalDateTime checkIn;
    private LocalDateTime checkOut;
    private String status;
}
