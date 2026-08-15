package com.example.apartmentmanagement.controller;

import com.example.apartmentmanagement.dto.apartment.ApartmentBlockPatchDto;
import com.example.apartmentmanagement.dto.apartment.ApartmentBlockRequestDto;
import com.example.apartmentmanagement.service.domain.ApartmentBlockService;
import com.example.apartmentmanagement.util.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/blocks")
@RequiredArgsConstructor
public class ApartmentBlockController {

    private final ApartmentBlockService blockService;

    @PreAuthorize("hasAuthority('BLOCK_CREATE')")
    @PostMapping
    public ApiResponse<?> createBlock(
            @RequestBody ApartmentBlockRequestDto dto) {

        return new ApiResponse<>(
                true,
                "Block created successfully",
                blockService.createBlock(dto)
        );
    }

    @PreAuthorize("hasAuthority('BLOCK_VIEW')")
    @GetMapping
    public ApiResponse<?> getBlocks() {
        return new ApiResponse<>(
                true,
                "Blocks fetched successfully",
                blockService.getAllBlocks()
        );
    }

    @PreAuthorize("hasAuthority('BLOCK_VIEW_BLOCK_ID')")
    @GetMapping("/{id}")
    public ApiResponse<?> getBlock(@PathVariable Long id) {
        return new ApiResponse<>(
                true,
                "Block fetched successfully",
                blockService.getBlock(id)
        );
    }

    @PreAuthorize("hasAuthority('BLOCK_DELETE')")
    @DeleteMapping("/{id}")
    public ApiResponse<?> deleteBlock(@PathVariable Long id) {

        blockService.deleteBlock(id);

        return new ApiResponse<>(
                true,
                "Block deleted successfully",
                null
        );
    }
    @PreAuthorize("hasAuthority('BLOCK_UPDATE')")
    @PatchMapping("/{id}")
    public ApiResponse<?> patchBlock(
            @PathVariable Long id,
            @RequestBody ApartmentBlockPatchDto dto
    ) {
        return new ApiResponse<>(
                true,
                "Block updated successfully",
                blockService.patchBlock(id, dto)
        );
    }
}
