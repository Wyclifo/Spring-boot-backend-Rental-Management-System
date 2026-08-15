package com.example.apartmentmanagement.util;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder

@AllArgsConstructor
public class ApiResponse <T>{
    private boolean success;

    private String message;

    private T data;
}
