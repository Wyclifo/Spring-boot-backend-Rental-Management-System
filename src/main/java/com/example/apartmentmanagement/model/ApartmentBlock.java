package com.example.apartmentmanagement.model;
import lombok.*;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "apartment_blocks")
@Getter
@Setter
@NoArgsConstructor
public class ApartmentBlock {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "block_name", length = 50, nullable = false, unique = true)
    private String blockName;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(nullable = false)
    private Integer floors;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    // Auto-set timestamp
    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }
}
