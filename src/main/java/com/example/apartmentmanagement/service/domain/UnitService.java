package com.example.apartmentmanagement.service.domain;

import com.example.apartmentmanagement.dto.unit.UnitPatchRequestDto;
import com.example.apartmentmanagement.dto.unit.UnitRequestDto;
import com.example.apartmentmanagement.dto.unit.UnitResponseDto;
import com.example.apartmentmanagement.util.ApiResponse;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

public interface  UnitService {
    UnitResponseDto createUnit(UnitRequestDto dto);

    List<UnitResponseDto> getAllUnits();

    List<UnitResponseDto> getVacantUnits();

    List<UnitResponseDto> getOccupiedUnits();

    List<UnitResponseDto> getMaintenanceUnits();
    List<UnitResponseDto> getReservedUnits();

    UnitResponseDto updateStatus(Long unitId, String status);
    UnitResponseDto patchUnit(Long id, UnitPatchRequestDto dto);
    void deleteUnit(Long id);
}
