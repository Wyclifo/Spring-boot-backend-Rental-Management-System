package com.example.apartmentmanagement.dto.visitor;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class VisitorNotificationDTO {
    private String message;
    private Long visitorId;
    private Long tenantId;
    private String status;
    private VisitorEventType eventType;
}
