package com.example.apartmentmanagement.dto.visitor;

import lombok.*;

import java.time.LocalDateTime;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VisitorResponseDTO {
    private Long id;
    private String visitorName;
    private String phone;
    private String nationalId;
    private String purpose;
    private LocalDateTime createdAt;
}
