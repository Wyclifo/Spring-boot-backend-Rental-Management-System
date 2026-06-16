package com.example.apartmentmanagement.controller;


import com.example.apartmentmanagement.dto.unit.UnitRequestDto;
import com.example.apartmentmanagement.service.domain.UnitService;
import com.example.apartmentmanagement.util.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/units")
@RequiredArgsConstructor
public class UnitController {
    private final UnitService unitService;

    @PreAuthorize("hasAuthority('UNIT_CREATE')")
    @PostMapping
    public ApiResponse<?> createUnit(
            @RequestBody UnitRequestDto dto) {

        return new ApiResponse<>(
                true,
                "Unit created successfully",
                unitService.createUnit(dto)
        );
    }

    @PreAuthorize("hasAuthority('UNIT_VIEW')")
    @GetMapping
    public ApiResponse<?> getAllUnits() {
        return new ApiResponse<>(
                true,
                "Units fetched successfully",
                unitService.getAllUnits()
        );
    }


    @PreAuthorize("hasAuthority('UNIT_VIEW_VACANT')")
    @GetMapping("/vacant")
    public ApiResponse<?> getVacantUnits() {
        return new ApiResponse<>(
                true,
                "Vacant units fetched successfully",
                unitService.getVacantUnits()
        );
    }

    @PreAuthorize("hasAuthority('UNIT_VIEW_OCCUPIED')")
    @GetMapping("/occupied")
    public ApiResponse<?> getOccupiedUnits() {
        return new ApiResponse<>(
                true,
                "Occupied units fetched successfully",
                unitService.getOccupiedUnits()
        );
    }

    @PreAuthorize("hasAuthority('UNIT_VIEW_MAINTAINANCE')")
    @GetMapping("/maintenance")
    public ApiResponse<?> getMaintenanceUnits() {
        return new ApiResponse<>(
                true,
                "Maintenance units fetched successfully",
                unitService.getMaintenanceUnits()
        );
    }

    @PreAuthorize("hasAuthority('UNIT_UPDATE_STATUS')")
    @PatchMapping("/{id}/status")
    public ApiResponse<?> updateStatus(
            @PathVariable Long id,
            @RequestParam String status) {

        return new ApiResponse<>(
                true,
                "Unit status updated successfully",
                unitService.updateStatus(id, status)
        );
    }
    @PreAuthorize("hasAuthority('UNIT_GET_STATUS')")
    @GetMapping("/reserved")
    public ApiResponse<?> getReservedUnits() {

        return new ApiResponse<>(
                true,
                "Reserved units fetched successfully",
                unitService.getReservedUnits()
        );
    }
}
