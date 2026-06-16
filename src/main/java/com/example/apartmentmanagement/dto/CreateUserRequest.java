package com.example.apartmentmanagement.dto;
import lombok.Data;

import java.util.Set;

@Data
public class CreateUserRequest {
    private String firstName;

    private String lastName;

    private String email;

    private String phone;

    private String password;

    private String profilePicture;

    private Set<String> roles;
}
