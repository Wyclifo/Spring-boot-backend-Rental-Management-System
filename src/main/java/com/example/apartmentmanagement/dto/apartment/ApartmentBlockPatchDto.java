package com.example.apartmentmanagement.dto.apartment;
import lombok.Data;

@Data
public class ApartmentBlockPatchDto {
    private String blockName;
    private String description;
    private Integer floors;
}
