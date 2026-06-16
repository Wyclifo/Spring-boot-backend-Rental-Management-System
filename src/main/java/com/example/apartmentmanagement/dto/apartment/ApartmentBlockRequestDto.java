package com.example.apartmentmanagement.dto.apartment;

import lombok.Data;

@Data
public class ApartmentBlockRequestDto {
    private String blockName;

    private String description;

    private Integer floors;
}
