package com.example.apartmentmanagement.model;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;

@Entity
@Table(name = "maintenance_requests")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MaintenanceRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Request made by tenant
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tenant_id", nullable = false)
    private Tenant tenant;

    // Related unit
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "unit_id", nullable = false)
    private Unit unit;

    @Column(name = "title", length = 255, nullable = false)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Priority priority;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private MaintenanceStatus status;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "labor_cost")
    private BigDecimal laborCost;

    @Column(name = "material_cost")
    private BigDecimal materialCost;
    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();

        if (this.status == null) {
            this.status = MaintenanceStatus.OPEN;
        }

        if (this.priority == null) {
            this.priority = Priority.MEDIUM;
        }
    }
    // MaintenanceAssignment
    @OneToOne(mappedBy = "maintenanceRequest",
            cascade = CascadeType.ALL,
            orphanRemoval = true)
    private MaintenanceAssignment assignment;

    public enum Priority {
        LOW,
        MEDIUM,
        HIGH
    }
    public enum MaintenanceStatus {
        OPEN,
        ASSIGNED,
        IN_PROGRESS,
        COMPLETED,
        CLOSED,
        FAILED
    }


}
