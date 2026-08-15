package com.example.apartmentmanagement.controller.auth;

import com.example.apartmentmanagement.dto.*;
import com.example.apartmentmanagement.security.JwtService;
import com.example.apartmentmanagement.service.AuthService;
import com.example.apartmentmanagement.service.TokenBlacklistService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {
    private final AuthService authService;
    private final TokenBlacklistService   tokenBlacklistService;
    private final JwtService jwtService;

    @Autowired
    public AuthController(AuthService authService, TokenBlacklistService tokenBlacklistService, JwtService jwtService ) {
        this.authService = authService;
        this.tokenBlacklistService = tokenBlacklistService;
        this.jwtService = jwtService;

    }

    @PostMapping("/register")
    public ApiMessageResponse register(@RequestBody RegisterRequest request){
        return authService.register(request);
    }

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request){
        return authService.login(request);
    }

    @PostMapping("/logout")
    public ApiMessageResponse logout(@RequestHeader("Authorization") String authHeader) {

        String token = authHeader.substring(7);

        // extract expiry from JWT
        Date expiry = jwtService.extractExpiration(token);

        tokenBlacklistService.blacklist(token, expiry.toInstant()
                .atZone(ZoneId.systemDefault())
                .toLocalDateTime());

        return new ApiMessageResponse(
                true,
                "Logged out successfully",
                LocalDateTime.now()
        );
    }

    @PostMapping("/forgot-password")
    public ApiMessageResponse forgotPassword(@RequestBody ForgotPasswordRequest request) {
        authService.sendResetToken(request.getEmail());
        return new ApiMessageResponse(
                true,
                "Password reset link sent if email exists",
                LocalDateTime.now()
        );
    }

    @PostMapping("/reset-password")
    public ApiMessageResponse resetPassword(@RequestBody ResetPasswordRequest request) {
        authService.resetPassword(request);
        return new ApiMessageResponse(
                true,
                "Password reset successful",
                LocalDateTime.now()
        );
    }

    @PostMapping("/change-password")
    public ApiMessageResponse changePassword(
            @RequestHeader("Authorization") String authHeader,
            @RequestBody ChangePasswordRequest request
    ) {

        String token = authHeader.substring(7);
        String email = jwtService.extractEmail(token);

        authService.changePassword(email, request);

        return new ApiMessageResponse(
                true,
                "Password changed successfully",
                LocalDateTime.now()
        );
    }

}
