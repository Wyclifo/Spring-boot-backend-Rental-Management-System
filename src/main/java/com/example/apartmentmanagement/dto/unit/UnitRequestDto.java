package com.example.apartmentmanagement.dto.unit;

import lombok.Data;

import java.math.BigDecimal;
@Data
public class UnitRequestDto {
    private Long blockId;

    private String unitNumber;

    private Integer floorNumber;

    private Integer bedrooms;

    private Integer bathrooms;

    private BigDecimal monthlyRent;

    private String status;
}
