package com.example.apartmentmanagement.controller.auth;

import com.example.apartmentmanagement.dto.CreateUserRequest;
import com.example.apartmentmanagement.dto.UpdateUserRequest;
import com.example.apartmentmanagement.dto.UserResponse;
import com.example.apartmentmanagement.service.UserServiceImplementation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/users")

public class UserController {
    private final UserServiceImplementation userServiceImplementation;
    @Autowired
    public UserController(UserServiceImplementation userServiceImplementation) {
        this.userServiceImplementation = userServiceImplementation;
    }


    @PreAuthorize("hasAuthority('USER_CREATE')")
    @PostMapping
    public UserResponse createUser(
            @RequestBody CreateUserRequest request
    ) {
        return userServiceImplementation.createUser(request);
    }
    @PreAuthorize("hasAuthority('USER_UPDATE')")
    @PutMapping("/{id}")
    public UserResponse updateUser(
            @PathVariable Long id,
            @RequestBody UpdateUserRequest request
    ) {
        return userServiceImplementation.updateUser(id, request);
    }

    @PreAuthorize("hasAuthority('USER_DEACTIVATE')")
    @PutMapping("/{id}/deactivate")
    public void deactivateUser(
            @PathVariable Long id
    ) {
        userServiceImplementation.deactivateUser(id);
    }
    @PreAuthorize("hasAuthority('USER_ACTIVATE')")
    @PutMapping("/{id}/activate")
    public void activateUser(
            @PathVariable Long id
    ) {
        userServiceImplementation.activateUser(id);
    }

    @PreAuthorize("hasAuthority('ROLE_ASSIGN')")
    @PutMapping("/{id}/assign-role/{role}")
    public UserResponse assignRole(
            @PathVariable Long id,
            @PathVariable String role
    ) {
        return userServiceImplementation.assignRole(id, role);
    }

    @PreAuthorize("hasAuthority('ROLE_VIEW_USER')")
    @GetMapping("/{id}")
    public UserResponse getUser(
            @PathVariable Long id
    ) {
        return userServiceImplementation.getUser(id);
    }

    @PreAuthorize("hasAuthority('ROLE_VIEW_ALL_USERS')")
    @GetMapping
    public List<UserResponse> getAllUsers() {
        return userServiceImplementation.getAllUsers();
    }


}
