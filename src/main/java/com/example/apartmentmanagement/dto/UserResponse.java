package com.example.apartmentmanagement.dto;
import lombok.Builder;
import lombok.Data;

import java.util.Set;

@Data
@Builder
public class UserResponse {
    private Long id;

    private String firstName;

    private String lastName;

    private String email;

    private String phone;

    private String profilePicture;

    private Boolean active;

    private Set<String> roles;
}
