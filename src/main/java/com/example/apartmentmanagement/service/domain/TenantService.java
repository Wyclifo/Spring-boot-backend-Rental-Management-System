package com.example.apartmentmanagement.service.domain;
import com.example.apartmentmanagement.dto.*;
import com.example.apartmentmanagement.dto.tenant.TenantRequestDto;
import com.example.apartmentmanagement.dto.tenant.TenantResponseDto;
import com.example.apartmentmanagement.dto.tenant.TransferTenantRequestDto;
import com.example.apartmentmanagement.dto.tenant.TransferTenantResponseDto;

import java.util.List;

public interface TenantService {
    TenantResponseDto registerTenant(TenantRequestDto request);

    TenantResponseDto getTenant(Long id);

    List<TenantResponseDto> getAllTenants();

    TenantResponseDto updateTenant(Long id, TenantRequestDto request);

    void deleteTenant(Long id);

    TenantResponseDto assignUnit(AssignUnitRequestDto request);

    TransferTenantResponseDto transferTenant(TransferTenantRequestDto request);

}
