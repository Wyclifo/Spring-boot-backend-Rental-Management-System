package com.example.apartmentmanagement.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "notifications")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Notification {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Recipient of the notification
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false, length = 255)
    private String title;

    @Enumerated(EnumType.STRING)
    @Column(name = "notification_type")
    private  NotificationType notificationType;


    @Column(columnDefinition = "TEXT", nullable = false)
    private String message;

    @Column(name = "read_status", nullable = false)
    private Boolean readStatus;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "read_at")
    private LocalDateTime readAt;

    @Column(name="action_url")
    private String actionUrl;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();

        if (this.readStatus == null) {
            this.readStatus = false;
        }
    }
    @PreUpdate
    protected void onUpdate() {
        this.createdAt = LocalDateTime.now();
        if (this.readStatus == null) {
            this.readStatus = false;
        }

    }
    public enum NotificationType {
        INVOICE,
        PAYMENT,
        MAINTENANCE,
        COMPLAINT,
        VISITOR,
        SYSTEM,

    }
}
