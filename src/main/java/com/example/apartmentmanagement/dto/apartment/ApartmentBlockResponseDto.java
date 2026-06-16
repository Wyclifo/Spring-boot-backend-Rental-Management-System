package com.example.apartmentmanagement.dto.apartment;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
@Data
@Builder
public class ApartmentBlockResponseDto {
    private Long id;

    private String blockName;

    private String description;

    private Integer floors;

    private LocalDateTime createdAt;
}
