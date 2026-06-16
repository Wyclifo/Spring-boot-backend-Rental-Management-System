package com.example.apartmentmanagement.repository;

import com.example.apartmentmanagement.model.BlacklistedToken;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;


public interface BlacklistedTokenRepository extends JpaRepository<BlacklistedToken, Long> {
    Optional<BlacklistedToken> findByToken(String token);

    boolean existsByToken(String token);

}
