package com.example.apartmentmanagement.service;

import com.example.apartmentmanagement.dto.unit.UnitPatchRequestDto;
import com.example.apartmentmanagement.dto.unit.UnitRequestDto;
import com.example.apartmentmanagement.dto.unit.UnitResponseDto;
import com.example.apartmentmanagement.model.ApartmentBlock;
import com.example.apartmentmanagement.model.Unit;
import com.example.apartmentmanagement.repository.ApartmentBlockRepository;
import com.example.apartmentmanagement.repository.UnitRepository;
import com.example.apartmentmanagement.service.domain.UnitService;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.List;

@Service
public class UnitServiceImpl implements UnitService {
    private final UnitRepository unitRepository;
    private final ApartmentBlockRepository blockRepository;

    public UnitServiceImpl(UnitRepository unitRepository, ApartmentBlockRepository blockRepository) {
        this.unitRepository = unitRepository;
        this.blockRepository = blockRepository;
    }

    @Override
    public UnitResponseDto createUnit(UnitRequestDto dto) {

        ApartmentBlock block = blockRepository.findById(dto.getBlockId())
                .orElseThrow(() -> new RuntimeException("Block not found"));

        if (unitRepository.existsByUnitNumber(dto.getUnitNumber())) {
            throw new RuntimeException("Unit already exists");
        }

        Unit unit = new Unit();
        unit.setBlock(block);
        unit.setUnitNumber(dto.getUnitNumber());
        unit.setFloorNumber(dto.getFloorNumber());
        unit.setBedrooms(dto.getBedrooms());
        unit.setBathrooms(dto.getBathrooms());
        unit.setMonthlyRent(dto.getMonthlyRent());

        if (dto.getStatus() != null) {
            unit.setStatus(Unit.UnitStatus.valueOf(dto.getStatus()));
        }

        return map(unitRepository.save(unit));
    }

    @Override
    public List<UnitResponseDto> getAllUnits() {
        return unitRepository.findAll()
                .stream()
                .map(this::map)
                .toList();
    }

    @Override
    public List<UnitResponseDto> getVacantUnits() {
        return unitRepository.findByStatus(Unit.UnitStatus.VACANT)
                .stream()
                .map(this::map)
                .toList();
    }

    @Override
    public List<UnitResponseDto> getOccupiedUnits() {
        return unitRepository.findByStatus(Unit.UnitStatus.OCCUPIED)
                .stream()
                .map(this::map)
                .toList();
    }

    @Override
    public List<UnitResponseDto> getMaintenanceUnits() {
        return unitRepository.findByStatus(Unit.UnitStatus.MAINTENANCE)
                .stream()
                .map(this::map)
                .toList();
    }

    @Override
    public UnitResponseDto updateStatus(Long unitId, String status) {

        Unit unit = unitRepository.findById(unitId)
                .orElseThrow(() -> new RuntimeException("Unit not found"));

        unit.setStatus(Unit.UnitStatus.valueOf(status));

        return map(unitRepository.save(unit));
    }

    private UnitResponseDto map(Unit unit) {

        return UnitResponseDto.builder()
                .id(unit.getId())
                .blockId(unit.getBlock().getId())
                .blockName(unit.getBlock().getBlockName())
                .unitNumber(unit.getUnitNumber())
                .floorNumber(unit.getFloorNumber())
                .bedrooms(unit.getBedrooms())
                .bathrooms(unit.getBathrooms())
                .monthlyRent(unit.getMonthlyRent())
                .status(unit.getStatus().name())
                .build();
    }
    @Override
    public List<UnitResponseDto> getReservedUnits() {

        return unitRepository.findByStatus(Unit.UnitStatus.RESERVED)
                .stream()
                .map(this::map)
                .toList();
    }


    @Override
    public UnitResponseDto patchUnit(Long unitId, UnitPatchRequestDto dto) {

        Unit unit = unitRepository.findById(unitId)
                .orElseThrow(() -> new RuntimeException("Unit not found"));
        if (unit.getStatus() == Unit.UnitStatus.OCCUPIED) {
            throw new RuntimeException("Occupied units cannot be modified");
        }
        // BLOCK UPDATE
        if (dto.getBlockId() != null) {
            ApartmentBlock block = blockRepository.findById(dto.getBlockId())
                    .orElseThrow(() -> new RuntimeException("Block not found"));
            unit.setBlock(block);
        }

        // UNIT NUMBER (with duplicate check)
        if (dto.getUnitNumber() != null) {

            if (!dto.getUnitNumber().equals(unit.getUnitNumber())
                    && unitRepository.existsByUnitNumber(dto.getUnitNumber())) {
                throw new RuntimeException("Unit already exists");
            }

            unit.setUnitNumber(dto.getUnitNumber());
        }

        // FLOOR
        if (dto.getFloorNumber() != null) {
            unit.setFloorNumber(dto.getFloorNumber());
        }

        // BEDROOMS
        if (dto.getBedrooms() != null) {
            unit.setBedrooms(dto.getBedrooms());
        }

        // BATHROOMS
        if (dto.getBathrooms() != null) {
            unit.setBathrooms(dto.getBathrooms());
        }

        // RENT
        if (dto.getMonthlyRent() != null) {
            unit.setMonthlyRent(BigDecimal.valueOf(dto.getMonthlyRent()));
        }

        // STATUS (safe enum handling)
        if (dto.getStatus() != null) {
            try {
                unit.setStatus(Unit.UnitStatus.valueOf(dto.getStatus()));
            } catch (IllegalArgumentException e) {
                throw new RuntimeException("Invalid status value");
            }
        }

        Unit saved = unitRepository.save(unit);

        return map(saved);
    }

    @Override
    public void deleteUnit(Long unitId) {

        Unit unit = unitRepository.findById(unitId)
                .orElseThrow(() -> new RuntimeException("Unit not found"));

        // OPTIONAL BUSINESS RULE (recommended)
        if (unit.getStatus() == Unit.UnitStatus.OCCUPIED) {
            throw new RuntimeException("Cannot delete an occupied unit");
        }


        try {
            unitRepository.delete(unit);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
