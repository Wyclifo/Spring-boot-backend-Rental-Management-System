package com.example.apartmentmanagement.dto.visitor;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VisitorLogRequestDTO {
    private Long visitorId;
    private Long tenantId;
}
