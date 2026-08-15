package com.example.apartmentmanagement.model;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "maintenance_assignments")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MaintenanceAssignment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Each assignment is linked to a maintenance request
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "maintenance_request_id", nullable = false, unique = true)
    private MaintenanceRequest maintenanceRequest;

    // Technician is a user (from users table)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "technician_id", nullable = false)
    private User technician;

    @Column(name = "assigned_date", nullable = false)
    private LocalDateTime assignedDate;

    @Column(name = "completion_date")
    private LocalDateTime completionDate;



    @PrePersist
    protected void onCreate() {
        this.assignedDate = LocalDateTime.now();
    }
}
