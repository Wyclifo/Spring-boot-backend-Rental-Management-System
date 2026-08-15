package com.example.apartmentmanagement.dto.unit;
import lombok.Data;

@Data
public class UnitPatchRequestDto {
    private Long blockId;

    private String unitNumber;

    private Integer floorNumber;

    private Integer bedrooms;

    private Integer bathrooms;

    private Double monthlyRent;

    private String status;
}
