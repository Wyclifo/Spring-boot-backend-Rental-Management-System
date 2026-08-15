package com.example.apartmentmanagement.repository;

import com.example.apartmentmanagement.model.Unit;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface UnitRepository   extends JpaRepository<Unit, Long> {
    List<Unit> findByStatus(Unit.UnitStatus status);

    List<Unit> findByBlockId(Long blockId);

    long count();




    boolean existsByUnitNumber(String unitNumber);

    long countByStatus(Unit.UnitStatus status);

    boolean existsByBlockId(Long blockId);
}
