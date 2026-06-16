package com.example.apartmentmanagement.service;

import com.example.apartmentmanagement.dto.lease.LeaseRequestDto;
import com.example.apartmentmanagement.dto.lease.LeaseResponseDto;
import com.example.apartmentmanagement.dto.lease.TerminateLeaseRequestDto;
import com.example.apartmentmanagement.model.Lease;
import com.example.apartmentmanagement.model.Tenant;
import com.example.apartmentmanagement.model.Unit;
import com.example.apartmentmanagement.repository.LeaseRepository;
import com.example.apartmentmanagement.repository.TenantRepository;
import com.example.apartmentmanagement.repository.UnitRepository;
import com.example.apartmentmanagement.service.domain.LeaseDomainService;
import com.example.apartmentmanagement.service.domain.LeaseService;
import com.example.apartmentmanagement.util.LeaseMapper;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class LeaseServiceImpl implements LeaseService {

    private final LeaseRepository leaseRepository;
    private final TenantRepository tenantRepository;
    private final UnitRepository unitRepository;
    private final LeaseDomainService leaseDomainService;

    @Override
    public LeaseResponseDto createLease(LeaseRequestDto request) {

        Tenant tenant = findTenantById(request.getTenantId());
        Unit unit = findUnitById(request.getUnitId());

        boolean hasActiveLease = leaseRepository
                .findByTenantIdAndLeaseStatus(tenant.getId(), Lease.LeaseStatus.ACTIVE)
                .isPresent();

        if (hasActiveLease) {
            throw new IllegalStateException("Tenant already has an active lease");
        }

        boolean unitOccupied = leaseRepository
                .findByUnitIdAndLeaseStatus(unit.getId(), Lease.LeaseStatus.ACTIVE)
                .isPresent();

        if (unitOccupied) {
            throw new IllegalStateException("Unit is already occupied");
        }

        Lease lease = leaseDomainService.createLease(
                tenant,
                unit,
                request.getDepositAmount(),
                request.getStartDate()
        );

        return LeaseMapper.toResponse(lease);
    }

    @Override
    public LeaseResponseDto terminateLease(TerminateLeaseRequestDto request) {

        Lease lease = findLeaseById(request.getLeaseId());

        leaseDomainService.terminateLease(lease, request.getTerminationDate());

        return LeaseMapper.toResponse(lease);
    }

    private Tenant findTenantById(Long id) {
        return tenantRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Tenant not found with id: " + id));
    }
    @Override
    public LeaseResponseDto getLease(Long id) {

        Lease lease = findLeaseById(id);

        return LeaseMapper.toResponse(lease);
    }
    @Override
    public List<LeaseResponseDto> getAllLeases() {

        return leaseRepository.findAll()
                .stream()
                .map(LeaseMapper::toResponse)
                .toList();
    }
    private Unit findUnitById(Long id) {
        return unitRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Unit not found with id: " + id));
    }

    private Lease findLeaseById(Long id) {
        return leaseRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Lease not found with id: " + id));
    }
}
