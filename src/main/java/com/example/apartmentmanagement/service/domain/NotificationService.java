package com.example.apartmentmanagement.service.domain;

import com.example.apartmentmanagement.dto.visitor.VisitorNotificationDTO;

public interface NotificationService {
    void sendVisitorUpdate(VisitorNotificationDTO dto);
    void sendAlert(String message, Long tenantId);
    void sendToAdmin(VisitorNotificationDTO dto);
}

