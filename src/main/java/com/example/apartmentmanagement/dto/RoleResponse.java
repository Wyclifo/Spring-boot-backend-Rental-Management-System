package com.example.apartmentmanagement.dto;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class RoleResponse {
    private Long id;

    private String name;

    private String description;

    private List<String> permissions;
}
