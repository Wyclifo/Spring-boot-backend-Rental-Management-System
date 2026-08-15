package com.example.apartmentmanagement.service;

import com.example.apartmentmanagement.dto.CreateUserRequest;
import com.example.apartmentmanagement.dto.UpdateUserRequest;
import com.example.apartmentmanagement.dto.UserResponse;
import com.example.apartmentmanagement.model.Role;
import com.example.apartmentmanagement.model.User;
import com.example.apartmentmanagement.repository.RoleRepository;
import com.example.apartmentmanagement.repository.UserRepository;
import com.example.apartmentmanagement.service.domain.UserService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
@Service

public class UserServiceImplementation implements UserService {
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImplementation(UserRepository userRepository, RoleRepository roleRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public UserResponse createUser(
            CreateUserRequest request
    ) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        User user = new User();

        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setEmail(request.getEmail());
        user.setPhone(request.getPhone());
        user.setProfilePicture(request.getProfilePicture());

        user.setPasswordHash(
                passwordEncoder.encode(
                        request.getPassword()
                )
        );

        Set<Role> roles = new HashSet<>();

        for (String roleName : request.getRoles()) {

            Role role = roleRepository
                    .findByName(roleName)
                    .orElseThrow(() ->
                            new RuntimeException(
                                    "Role not found"
                            ));

            roles.add(role);
        }

        user.setRoles(roles);

        userRepository.save(user);

        return mapToResponse(user);
    }

    @Override
    public UserResponse updateUser(
            Long userId,
            UpdateUserRequest request
    ) {

        User user = userRepository
                .findById(userId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "User not found"
                        ));

        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setPhone(request.getPhone());
        user.setProfilePicture(
                request.getProfilePicture()
        );

        userRepository.save(user);

        return mapToResponse(user);
    }

    @Override
    public void deactivateUser(Long userId) {

        User user = userRepository
                .findById(userId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "User not found"
                        ));

        user.setActive(false);

        userRepository.save(user);
    }
    @Override
    public void activateUser(Long userId) {

        User user = userRepository
                .findById(userId)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        user.setActive(true);

        userRepository.save(user);
    }
    @Override
    public UserResponse assignRole(
            Long userId,
            String roleName
    ) {

        User user = userRepository
                .findById(userId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "User not found"
                        ));

        Role role = roleRepository
                .findByName(roleName)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Role not found"
                        ));

        user.getRoles().add(role);

        userRepository.save(user);

        return mapToResponse(user);
    }

    @Override
    public UserResponse getUser(Long userId) {

        User user = userRepository
                .findById(userId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "User not found"
                        ));

        return mapToResponse(user);
    }

    @Override
    public List<UserResponse> getAllUsers() {

        return userRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    private UserResponse mapToResponse(
            User user
    ) {

        return UserResponse.builder()
                .id(user.getId())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .email(user.getEmail())
                .phone(user.getPhone())
                .profilePicture(
                        user.getProfilePicture()
                )
                .active(user.getActive())
                .roles(
                        user.getRoles()
                                .stream()
                                .map(Role::getName)
                                .collect(
                                        java.util.stream.Collectors.toSet()
                                )
                )
                .build();
    }

}
