package com.example.apartmentmanagement.controller.tenants;

import com.example.apartmentmanagement.dto.*;
import com.example.apartmentmanagement.dto.tenant.TenantRequestDto;
import com.example.apartmentmanagement.dto.tenant.TenantResponseDto;
import com.example.apartmentmanagement.dto.tenant.TransferTenantRequestDto;
import com.example.apartmentmanagement.dto.tenant.TransferTenantResponseDto;
import com.example.apartmentmanagement.service.domain.TenantService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/tenants")
@RequiredArgsConstructor
public class TenantController {
    private final TenantService tenantService;

    // REGISTER TENANT
    @PreAuthorize("hasAuthority('REGISTER_TENANT')")
    @PostMapping
    public ResponseEntity<TenantResponseDto> registerTenant(
            @Valid @RequestBody TenantRequestDto request
    ) {
        return ResponseEntity.ok(tenantService.registerTenant(request));
    }

    // GET TENANT BY ID
    @PreAuthorize("hasAuthority('GET_TENANT_BY_ID')")
    @GetMapping("/{id}")
    public ResponseEntity<TenantResponseDto> getTenant(@PathVariable Long id) {
        return ResponseEntity.ok(tenantService.getTenant(id));
    }

    // GET ALL TENANTS
    @PreAuthorize("hasAuthority('GET_ALL_TENANTS')")
    @GetMapping
    public ResponseEntity<List<TenantResponseDto>> getAllTenants() {
        return ResponseEntity.ok(tenantService.getAllTenants());
    }

    // UPDATE TENANT
    @PreAuthorize("hasAuthority('UPDATE_TENANT')")
    @PutMapping("/{id}")
    public ResponseEntity<TenantResponseDto> updateTenant(
            @PathVariable Long id,
            @Valid @RequestBody TenantRequestDto request
    ) {
        return ResponseEntity.ok(tenantService.updateTenant(id, request));
    }

    // DELETE TENANT
    @PreAuthorize("hasAuthority('DELETE_TENANT')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTenant(@PathVariable Long id) {
        tenantService.deleteTenant(id);
        return ResponseEntity.noContent().build();
    }

    // ASSIGN UNIT (CREATE LEASE)
    @PreAuthorize("hasAuthority('CREATE_LEASE')")
    @PostMapping("/assign-unit")
    public ResponseEntity<TenantResponseDto> assignUnit(
            @Valid @RequestBody AssignUnitRequestDto request
    ) {
        return ResponseEntity.ok(tenantService.assignUnit(request));
    }

    // TRANSFER TENANT
    @PreAuthorize("hasAuthority('TRANSFER_TENANT')")
    @PostMapping("/transfer")
    public ResponseEntity<TransferTenantResponseDto> transferTenant(
            @Valid @RequestBody TransferTenantRequestDto request
    ) {
        return ResponseEntity.ok(tenantService.transferTenant(request));
    }
}
