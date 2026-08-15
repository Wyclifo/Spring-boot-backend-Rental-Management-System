package com.example.apartmentmanagement.service.domain;


import com.example.apartmentmanagement.dto.apartment.ApartmentBlockPatchDto;
import com.example.apartmentmanagement.dto.apartment.ApartmentBlockRequestDto;
import com.example.apartmentmanagement.dto.apartment.ApartmentBlockResponseDto;

import java.util.List;

public interface ApartmentBlockService {
    ApartmentBlockResponseDto createBlock(ApartmentBlockRequestDto dto);

    List<ApartmentBlockResponseDto> getAllBlocks();

    ApartmentBlockResponseDto getBlock(Long id);

    void deleteBlock(Long id);
    ApartmentBlockResponseDto patchBlock(Long id, ApartmentBlockPatchDto dto);
}
