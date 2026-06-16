package com.example.apartmentmanagement.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class ApiMessageResponse {
    private boolean success;
    private String message;
    private LocalDateTime timestamp;
}
