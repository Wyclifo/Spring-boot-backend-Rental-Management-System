package com.example.apartmentmanagement.service;

import com.example.apartmentmanagement.dto.*;
import com.example.apartmentmanagement.dto.tenant.TenantRequestDto;
import com.example.apartmentmanagement.dto.tenant.TenantResponseDto;
import com.example.apartmentmanagement.dto.tenant.TransferTenantRequestDto;
import com.example.apartmentmanagement.dto.tenant.TransferTenantResponseDto;
import com.example.apartmentmanagement.model.Lease;
import com.example.apartmentmanagement.model.Tenant;
import com.example.apartmentmanagement.model.Unit;
import com.example.apartmentmanagement.model.User;
import com.example.apartmentmanagement.repository.*;
import com.example.apartmentmanagement.service.domain.TenantService;
import com.example.apartmentmanagement.util.TenantMapper;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class TenantServiceImpl  implements TenantService {
    private final TenantRepository tenantRepository;
    private final UserRepository userRepository;
    private final UnitRepository unitRepository;
    private final LeaseRepository leaseRepository;
    private final ComplaintRepository complaintRepository;
    private final MaintenanceRequestRepository maintenanceRequestRepository;


    @Override
    public TenantResponseDto registerTenant(TenantRequestDto request) {

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new EntityNotFoundException("User not found"));

        Tenant tenant = new Tenant();

        tenant.setUser(user);
        tenant.setOccupation(request.getOccupation());
        tenant.setNationalId(request.getNationalId());
        tenant.setEmergencyContactName(request.getEmergencyContactName());
        tenant.setEmergencyContactPhone(request.getEmergencyContactPhone());

        tenantRepository.save(tenant);

        return TenantMapper.toResponse(tenant);
    }

    @Override
    public TenantResponseDto getTenant(Long id) {

        Tenant tenant = tenantRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Tenant not found"));

        return TenantMapper.toResponse(tenant);
    }

    @Override
    public List<TenantResponseDto> getAllTenants() {

        return tenantRepository.findAll()
                .stream()
                .map(TenantMapper::toResponse)
                .toList();
    }

    @Override
    public TenantResponseDto updateTenant(Long id, TenantRequestDto request) {

        Tenant tenant = tenantRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Tenant not found"));

        tenant.setOccupation(request.getOccupation());
        tenant.setNationalId(request.getNationalId());
        tenant.setEmergencyContactName(request.getEmergencyContactName());
        tenant.setEmergencyContactPhone(request.getEmergencyContactPhone());

        tenantRepository.save(tenant);

        return TenantMapper.toResponse(tenant);
    }

    @Override
    @Transactional
    public void deleteTenant(Long id) {

        Tenant tenant = tenantRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Tenant not found"));

        // delete dependent records first
        complaintRepository.deleteAllByTenant_Id(id);
        maintenanceRequestRepository.deleteAllByTenant_Id(id);
        leaseRepository.deleteAllByTenant_Id(id);
        tenantRepository.delete(tenant);
    }

    @Override
    public TenantResponseDto assignUnit(AssignUnitRequestDto request) {

        Tenant tenant = tenantRepository.findById(request.getTenantId())
                .orElseThrow(() -> new EntityNotFoundException("Tenant not found"));

        Unit unit = unitRepository.findById(request.getUnitId())
                .orElseThrow(() -> new EntityNotFoundException("Unit not found"));

        boolean hasActiveLease = leaseRepository
                .findByTenantIdAndLeaseStatus(tenant.getId(), Lease.LeaseStatus.ACTIVE)
                .isPresent();

        if (hasActiveLease) {
            throw new IllegalStateException("Tenant already has active lease");
        }

        boolean unitOccupied = leaseRepository
                .findByUnitIdAndLeaseStatus(unit.getId(), Lease.LeaseStatus.ACTIVE)
                .isPresent();

        if (unitOccupied) {
            throw new IllegalStateException("Unit already occupied");
        }

        Lease lease = new Lease();
        lease.setTenant(tenant);
        lease.setUnit(unit);
        lease.setDepositAmount(request.getDepositAmount());
        lease.setStartDate(request.getStartDate());
        lease.setLeaseStatus(Lease.LeaseStatus.ACTIVE);

        leaseRepository.save(lease);

        return TenantMapper.toResponse(tenant);
    }

    @Override
    public TransferTenantResponseDto transferTenant(TransferTenantRequestDto request) {

        Lease oldLease = leaseRepository
                .findByTenantIdAndLeaseStatus(request.getTenantId(), Lease.LeaseStatus.ACTIVE)
                .orElseThrow(() -> new EntityNotFoundException("Active lease not found"));

        Unit newUnit = unitRepository.findById(request.getNewUnitId())
                .orElseThrow(() -> new EntityNotFoundException("Unit not found"));

        boolean unitOccupied = leaseRepository
                .findByUnitIdAndLeaseStatus(newUnit.getId(), Lease.LeaseStatus.ACTIVE)
                .isPresent();

        if (unitOccupied) {
            throw new IllegalStateException("Target unit is already occupied");
        }

        oldLease.setLeaseStatus(Lease.LeaseStatus.TERMINATED);
        oldLease.setEndDate(request.getTransferDate());
        leaseRepository.save(oldLease);

        Lease newLease = new Lease();
        newLease.setTenant(oldLease.getTenant());
        newLease.setUnit(newUnit);
        newLease.setStartDate(request.getTransferDate());
        newLease.setDepositAmount(oldLease.getDepositAmount());
        newLease.setLeaseStatus(Lease.LeaseStatus.ACTIVE);

        leaseRepository.save(newLease);

        return TransferTenantResponseDto.builder()
                .tenantId(oldLease.getTenant().getId())
                .fullName(oldLease.getTenant().getUser().getFirstName())
                .oldUnit(oldLease.getUnit().getUnitNumber())
                .newUnit(newUnit.getUnitNumber())
                .transferDate(request.getTransferDate())
                .status("SUCCESS")
                .build();
    }
}
