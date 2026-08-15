package com.example.apartmentmanagement.service;

import com.example.apartmentmanagement.config.FrontendConfig;
import com.example.apartmentmanagement.dto.*;
import com.example.apartmentmanagement.model.Role;
import com.example.apartmentmanagement.model.User;
import com.example.apartmentmanagement.repository.RoleRepository;
import com.example.apartmentmanagement.repository.UserRepository;
import com.example.apartmentmanagement.security.JwtService;
import com.example.apartmentmanagement.service.emailservice.domain.EmailService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;

@Service
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final RoleRepository roleRepository;
    private final Map<String, String> resetTokens = new HashMap<>();
    private final EmailService emailService;
    private final FrontendConfig frontendConfig;

    public AuthService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            JwtService jwtService, RoleRepository roleRepository, EmailService emailService, FrontendConfig frontendConfig
    ) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.roleRepository = roleRepository;
        this.emailService = emailService;
        this.frontendConfig = frontendConfig;
    }

    public ApiMessageResponse register(RegisterRequest request) {

        // 1. Check duplicate email
        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            return new ApiMessageResponse(
                    false,
                    "Email already exists",
                    LocalDateTime.now()
            );
        }

        // 2. Create user entity
        User user = new User();
        user.setFirstName(request.getFirstName().trim());
        user.setLastName(request.getLastName().trim());
        user.setEmail(request.getEmail().trim().toLowerCase());
        user.setPhone(request.getPhoneNumber().trim());

        user.setPasswordHash(passwordEncoder.encode(request.getPassword()));

        user.setCreatedAt(LocalDateTime.now());
        user.setLastLogin(null);
//Super Admin
  if(Objects.equals(user.getEmail(), "wyclifouma60@gmail.com")) {

      Role superAdminRole =
              roleRepository.findByName("SUPERADMIN")
                      .orElseThrow(() ->
                              new RuntimeException(
                                      "TENANT role not found"
                              )
                      );

      user.setRoles(
              Set.of(superAdminRole)
      );
  }
        // 3. Save user
        userRepository.save(user);

        return new ApiMessageResponse(
                true,
                "User registered successfully",
                LocalDateTime.now()
        );
    }

    public LoginResponse login(LoginRequest request) {

        // 1. Fetch user
        User user = userRepository.findByEmail(request.getEmail().trim().toLowerCase())
                .orElseThrow(() -> new RuntimeException("Invalid credentials"));
        // 2. Check if user is active BEFORE password verification (optional order optimization)
        if (user.getActive() == null || !user.getActive()) {
            throw new RuntimeException("User account is deactivated");
        }
        // 2. Validate password
        boolean matches = passwordEncoder.matches(
                request.getPassword(),
                user.getPasswordHash()
        );

        if (!matches) {
            throw new RuntimeException("Invalid credentials");
        }

        // 3. Generate JWT token
        String token = jwtService.generateToken(user.getEmail());


        // 4. Update last login
        user.setLastLogin(LocalDateTime.now());
        userRepository.save(user);

        String role = user.getRoles()
                .stream()
                .findFirst()
                .map(Role::getName)
                .orElse("USER");

        return new LoginResponse(
                token,
                user.getEmail(),
                role
        );
    }

    public void sendResetToken(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        String token = UUID.randomUUID().toString();

        resetTokens.put(token, email);

        // TODO: send email (SMTP, SendGrid, etc.)
        System.out.println("Reset token: " + token);
        String resetLink = frontendConfig.getUrl()+"/reset-password?token=" + token;

        String emailBody = """
            <h3>Password Reset Request</h3>
            <p>Hello %s,</p>
            <p>We received a request to reset your password.</p>
            <p>Click the link below to reset:</p>
            <a href="%s">Reset Password</a>
            <p>If you did not request this, ignore this email.</p>
            """.formatted(user.getFirstName(), resetLink);

        emailService.sendRecoveryEmail(
                email,
                "Password Reset Request",
                emailBody
        );
    }

    public void resetPassword(ResetPasswordRequest request) {

        String email = resetTokens.get(request.getToken());

        if (email == null) {
            throw new RuntimeException("Invalid or expired token");
        }

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setPasswordHash(passwordEncoder.encode(request.getNewPassword()));
        userRepository.save(user);

        resetTokens.remove(request.getToken());
    }

    public void changePassword(String email, ChangePasswordRequest request) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // 1. Verify current password
        if (!passwordEncoder.matches(request.getCurrentPassword(), user.getPasswordHash())) {
            throw new RuntimeException("Current password is incorrect");
        }

        // 2. Validate new password (optional but recommended)
        if (request.getNewPassword().length() < 6) {
            throw new RuntimeException("Password too weak");
        }

        // 3. Update password
        user.setPasswordHash(passwordEncoder.encode(request.getNewPassword()));

        userRepository.save(user);
    }
}
