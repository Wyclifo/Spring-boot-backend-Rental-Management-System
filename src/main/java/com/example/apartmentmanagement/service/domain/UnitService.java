package com.example.apartmentmanagement.service.domain;

import com.example.apartmentmanagement.dto.unit.UnitRequestDto;
import com.example.apartmentmanagement.dto.unit.UnitResponseDto;

import java.util.List;

public interface  UnitService {
    UnitResponseDto createUnit(UnitRequestDto dto);

    List<UnitResponseDto> getAllUnits();

    List<UnitResponseDto> getVacantUnits();

    List<UnitResponseDto> getOccupiedUnits();

    List<UnitResponseDto> getMaintenanceUnits();
    List<UnitResponseDto> getReservedUnits();

    UnitResponseDto updateStatus(Long unitId, String status);
}
