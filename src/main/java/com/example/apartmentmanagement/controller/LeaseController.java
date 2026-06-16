package com.example.apartmentmanagement.controller;


import com.example.apartmentmanagement.dto.lease.LeaseRequestDto;
import com.example.apartmentmanagement.dto.lease.LeaseResponseDto;
import com.example.apartmentmanagement.dto.lease.TerminateLeaseRequestDto;
import com.example.apartmentmanagement.service.domain.LeaseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/leases")
@RequiredArgsConstructor
public class LeaseController {
    private final LeaseService leaseService;

    // CREATE LEASE
    @PreAuthorize("hasAuthority('CREATE_LEASE')")
    @PostMapping
    public ResponseEntity<LeaseResponseDto> createLease(
            @Valid @RequestBody LeaseRequestDto request
    ) {
        return ResponseEntity.ok(leaseService.createLease(request));
    }

    // GET LEASE BY ID
    @PreAuthorize("hasAuthority('GET_LEASE_BY_ID')")
    @GetMapping("/{id}")
    public ResponseEntity<LeaseResponseDto> getLease(@PathVariable Long id) {
        return ResponseEntity.ok(leaseService.getLease(id));
    }

    // GET ALL LEASES
    @PreAuthorize("hasAuthority('GET_ALL_LEASES')")
    @GetMapping
    public ResponseEntity<List<LeaseResponseDto>> getAllLeases() {
        return ResponseEntity.ok(leaseService.getAllLeases());
    }

    // TERMINATE LEASE
    @PreAuthorize("hasAuthority('TERMINATE_LEASE')")
    @PostMapping("/terminate")
    public ResponseEntity<LeaseResponseDto> terminateLease(
            @Valid @RequestBody TerminateLeaseRequestDto request
    ) {
        return ResponseEntity.ok(leaseService.terminateLease(request));
    }
}
