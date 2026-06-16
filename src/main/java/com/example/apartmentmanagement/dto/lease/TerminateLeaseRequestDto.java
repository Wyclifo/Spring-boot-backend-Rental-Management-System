package com.example.apartmentmanagement.dto.lease;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TerminateLeaseRequestDto {
    @NotNull(message = "Lease ID is required")
    private Long leaseId;

    @NotNull(message = "Termination date is required")
    @FutureOrPresent(message = "Termination date cannot be in the past")
    private LocalDate terminationDate;
}
