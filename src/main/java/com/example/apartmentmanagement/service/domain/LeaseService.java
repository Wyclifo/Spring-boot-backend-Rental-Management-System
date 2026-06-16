package com.example.apartmentmanagement.service.domain;

import com.example.apartmentmanagement.dto.lease.LeaseRequestDto;
import com.example.apartmentmanagement.dto.lease.LeaseResponseDto;
import com.example.apartmentmanagement.dto.lease.TerminateLeaseRequestDto;

import java.util.List;

public interface LeaseService {
    LeaseResponseDto createLease(LeaseRequestDto request);

    LeaseResponseDto getLease(Long id);

    List<LeaseResponseDto> getAllLeases();

    LeaseResponseDto terminateLease(TerminateLeaseRequestDto request);
}
