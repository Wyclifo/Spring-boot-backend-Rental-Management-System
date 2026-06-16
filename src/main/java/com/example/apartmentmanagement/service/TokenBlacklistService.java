package com.example.apartmentmanagement.service;

import com.example.apartmentmanagement.model.BlacklistedToken;
import com.example.apartmentmanagement.repository.BlacklistedTokenRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;
@Service
public class TokenBlacklistService {
    private final BlacklistedTokenRepository repository;

    public TokenBlacklistService(BlacklistedTokenRepository repository) {
        this.repository = repository;
    }

    public void blacklist(String token, LocalDateTime expiresAt) {

        if (!repository.existsByToken(token)) {
            BlacklistedToken blacklistedToken = BlacklistedToken.builder()
                    .token(token)
                    .blacklistedAt(LocalDateTime.now())
                    .expiresAt(expiresAt)
                    .build();

            repository.save(blacklistedToken);
        }
    }

    public boolean isBlacklisted(String token) {
        return repository.existsByToken(token);
    }
}
