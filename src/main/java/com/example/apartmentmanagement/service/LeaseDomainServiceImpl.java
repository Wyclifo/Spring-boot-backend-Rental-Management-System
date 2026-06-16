package com.example.apartmentmanagement.service;

import com.example.apartmentmanagement.model.Lease;
import com.example.apartmentmanagement.model.Tenant;
import com.example.apartmentmanagement.model.Unit;
import com.example.apartmentmanagement.repository.LeaseRepository;
import com.example.apartmentmanagement.service.domain.LeaseDomainService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
@Service
@RequiredArgsConstructor
public class LeaseDomainServiceImpl implements LeaseDomainService {
    private final LeaseRepository leaseRepository;

    @Override
    public Lease createLease(Tenant tenant,
                             Unit unit,
                             BigDecimal depositAmount,
                             LocalDate startDate) {

        Lease lease = new Lease();
        lease.setTenant(tenant);
        lease.setUnit(unit);
        lease.setDepositAmount(depositAmount);
        lease.setStartDate(startDate);
        lease.setLeaseStatus(Lease.LeaseStatus.ACTIVE);

        return leaseRepository.save(lease);
    }

    @Override
    public void terminateLease(Lease lease, LocalDate terminationDate) {

        if (lease.getLeaseStatus() == Lease.LeaseStatus.TERMINATED ||
                lease.getLeaseStatus() == Lease.LeaseStatus.EXPIRED) {
            throw new IllegalStateException("Lease already closed");
        }

        if (terminationDate.isBefore(lease.getStartDate())) {
            throw new IllegalArgumentException("Invalid termination date");
        }

        lease.setLeaseStatus(Lease.LeaseStatus.TERMINATED);
        lease.setEndDate(terminationDate);

        leaseRepository.save(lease);
    }
}
