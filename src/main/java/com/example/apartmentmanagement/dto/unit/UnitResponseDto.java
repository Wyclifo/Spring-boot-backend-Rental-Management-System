package com.example.apartmentmanagement.dto.unit;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class UnitResponseDto {

    private Long id;

    private Long blockId;

    private String blockName;

    private String unitNumber;

    private Integer floorNumber;

    private Integer bedrooms;

    private Integer bathrooms;

    private BigDecimal monthlyRent;

    private String status;
}
