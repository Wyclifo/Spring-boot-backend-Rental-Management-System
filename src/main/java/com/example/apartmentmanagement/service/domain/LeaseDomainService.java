package com.example.apartmentmanagement.service.domain;

import com.example.apartmentmanagement.model.Lease;
import com.example.apartmentmanagement.model.Tenant;
import com.example.apartmentmanagement.model.Unit;

import java.math.BigDecimal;
import java.time.LocalDate;

public interface LeaseDomainService {
    Lease createLease(Tenant tenant,
                      Unit unit,
                      BigDecimal depositAmount,
                      LocalDate startDate);

    void terminateLease(Lease lease, LocalDate terminationDate);
}
