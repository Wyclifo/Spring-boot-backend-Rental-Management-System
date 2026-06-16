package com.example.apartmentmanagement.repository;

import com.example.apartmentmanagement.model.ApartmentBlock;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ApartmentBlockRepository extends JpaRepository<ApartmentBlock, Long> {
    Optional<ApartmentBlock> findByBlockName(String blockName);

    boolean existsByBlockName(String blockName);
}
