package com.example.apartmentmanagement.service.visitor;

import com.example.apartmentmanagement.dto.visitor.VisitorNotificationDTO;
import com.example.apartmentmanagement.service.domain.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class NotificationServiceimpl implements NotificationService {
    private final SimpMessagingTemplate messagingTemplate;

    @Override
    public void sendVisitorUpdate(VisitorNotificationDTO dto) {
        messagingTemplate.convertAndSend("/topic/visitors", dto);
    }
    @Override
    public void sendAlert(String message, Long tenantId) {

        messagingTemplate.convertAndSend(
                "/topic/security/alerts/" + tenantId,
                message
        );
    }
    @Override
    public void sendToAdmin(VisitorNotificationDTO dto) {
        messagingTemplate.convertAndSend(
                "/topic/visitors/admin",
                dto
        );
    }
}
