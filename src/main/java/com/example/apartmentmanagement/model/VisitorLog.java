package com.example.apartmentmanagement.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "visitor_logs")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VisitorLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Visitor making the visit
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "visitor_id", nullable = false)
    private Visitor visitor;

    // Tenant being visited
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tenant_id", nullable = false)
    private Tenant tenant;

    // Security guard, manager, or receptionist who approved
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "approved_by")
    private User approvedBy;

    @Column(name = "check_in")
    private LocalDateTime checkIn;

    @Column(name = "check_out")
    private LocalDateTime checkOut;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private VisitorLogStatus status;

    @PrePersist
    protected void onCreate() {
        if (status == null) {
            status = VisitorLogStatus.PENDING;
        }
    }
    @PreUpdate
    protected void onUpdate() {
        if (status == null) {
            status = VisitorLogStatus.PENDING;
        }
    }
    public enum VisitorLogStatus {
        PENDING,
        APPROVED,
        DENIED,
    }
}
