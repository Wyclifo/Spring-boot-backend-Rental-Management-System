package com.example.apartmentmanagement.dto;
import lombok.Data;

@Data
public class CreatePermissionRequest {
    private String name;
    private String description;
}
