package com.example.apartmentmanagement.util;

import com.example.apartmentmanagement.dto.lease.LeaseResponseDto;
import com.example.apartmentmanagement.model.Lease;
import com.example.apartmentmanagement.model.Tenant;
import com.example.apartmentmanagement.model.Unit;

public class LeaseMapper {
    public static LeaseResponseDto toResponse(Lease lease) {

        if (lease == null) {
            return null;
        }

        Tenant tenant = lease.getTenant();
        Unit unit = lease.getUnit();

        String tenantName = null;
        String unitNumber = null;

        if (tenant != null && tenant.getUser() != null) {
            tenantName = tenant.getUser().getFirstName() + " " +
                    tenant.getUser().getLastName();
        }

        if (unit != null) {
            unitNumber = unit.getUnitNumber(); // adjust if field name differs
        }

        return LeaseResponseDto.builder()
                .leaseId(lease.getId())
                .tenantName(tenantName)
                .unitNumber(unitNumber)
                .startDate(lease.getStartDate())
                .endDate(lease.getEndDate())
                .depositAmount(lease.getDepositAmount())
                .status(
                        lease.getLeaseStatus() != null
                                ? lease.getLeaseStatus().name()
                                : null
                )
                .build();
    }
}
