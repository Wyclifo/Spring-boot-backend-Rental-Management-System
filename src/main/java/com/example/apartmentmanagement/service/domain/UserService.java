package com.example.apartmentmanagement.service.domain;

import com.example.apartmentmanagement.dto.CreateUserRequest;
import com.example.apartmentmanagement.dto.UpdateUserRequest;
import com.example.apartmentmanagement.dto.UserResponse;

import java.util.List;

public interface UserService {
    UserResponse createUser(CreateUserRequest request);

    UserResponse updateUser(
            Long userId,
            UpdateUserRequest request
    );

    void deactivateUser(Long userId);
    void activateUser(Long userId);
    UserResponse assignRole(
            Long userId,
            String roleName
    );

    UserResponse getUser(Long userId);

    List<UserResponse> getAllUsers();
}
