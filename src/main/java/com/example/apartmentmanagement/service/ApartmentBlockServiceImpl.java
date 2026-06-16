package com.example.apartmentmanagement.service;

import com.example.apartmentmanagement.dto.apartment.ApartmentBlockRequestDto;
import com.example.apartmentmanagement.dto.apartment.ApartmentBlockResponseDto;
import com.example.apartmentmanagement.model.ApartmentBlock;
import com.example.apartmentmanagement.repository.ApartmentBlockRepository;
import com.example.apartmentmanagement.service.domain.ApartmentBlockService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ApartmentBlockServiceImpl implements ApartmentBlockService {
    private final ApartmentBlockRepository blockRepository;

    public ApartmentBlockServiceImpl(ApartmentBlockRepository blockRepository) {
        this.blockRepository = blockRepository;
    }

    @Override
    public ApartmentBlockResponseDto createBlock(ApartmentBlockRequestDto dto) {

        if (blockRepository.existsByBlockName(dto.getBlockName())) {
            throw new RuntimeException("Block already exists");
        }

        ApartmentBlock block = new ApartmentBlock();
        block.setBlockName(dto.getBlockName());
        block.setDescription(dto.getDescription());
        block.setFloors(dto.getFloors());

        ApartmentBlock saved = blockRepository.save(block);

        return map(saved);
    }

    @Override
    public List<ApartmentBlockResponseDto> getAllBlocks() {
        return blockRepository.findAll()
                .stream()
                .map(this::map)
                .toList();
    }

    @Override
    public ApartmentBlockResponseDto getBlock(Long id) {

        ApartmentBlock block = blockRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Block not found"));

        return map(block);
    }

    @Override
    public void deleteBlock(Long id) {
        blockRepository.deleteById(id);
    }

    private ApartmentBlockResponseDto map(ApartmentBlock block) {
        return ApartmentBlockResponseDto.builder()
                .id(block.getId())
                .blockName(block.getBlockName())
                .description(block.getDescription())
                .floors(block.getFloors())
                .createdAt(block.getCreatedAt())
                .build();
    }
}
