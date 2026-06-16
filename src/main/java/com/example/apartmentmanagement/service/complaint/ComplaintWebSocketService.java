package com.example.apartmentmanagement.service.complaint;

import lombok.RequiredArgsConstructor;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor

public class ComplaintWebSocketService {
    private final SimpMessagingTemplate messagingTemplate;

    // =========================
    // ADMIN BROADCAST
    // =========================
    public void sendToAdmin(Object payload) {
        messagingTemplate.convertAndSend(
                "/topic/complaints/admin",
                payload
        );
    }

    // =========================
    // TENANT SPECIFIC TOPIC STYLE
    // =========================
    public void sendToTenant(Long tenantId, Object payload) {
        messagingTemplate.convertAndSend(
                "/topic/complaints/tenant." + tenantId,
                payload
        );
    }

    // =========================
    // BETTER (RECOMMENDED): USER QUEUE STYLE
    // =========================
    public void sendToTenantQueue(Long tenantId, Object payload) {
        messagingTemplate.convertAndSend(
                "/queue/complaints/" + tenantId,
                payload
        );
    }
}
