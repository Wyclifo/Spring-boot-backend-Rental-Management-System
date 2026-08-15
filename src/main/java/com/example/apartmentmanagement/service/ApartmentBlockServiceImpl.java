package com.example.apartmentmanagement.service;

import com.example.apartmentmanagement.dto.apartment.ApartmentBlockPatchDto;
import com.example.apartmentmanagement.dto.apartment.ApartmentBlockRequestDto;
import com.example.apartmentmanagement.dto.apartment.ApartmentBlockResponseDto;
import com.example.apartmentmanagement.model.ApartmentBlock;
import com.example.apartmentmanagement.repository.ApartmentBlockRepository;
import com.example.apartmentmanagement.repository.UnitRepository;
import com.example.apartmentmanagement.service.domain.ApartmentBlockService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ApartmentBlockServiceImpl implements ApartmentBlockService {
    private final ApartmentBlockRepository blockRepository;
private final UnitRepository unitRepository;
    public ApartmentBlockServiceImpl(ApartmentBlockRepository blockRepository, UnitRepository unitRepository) {
        this.blockRepository = blockRepository;

        this.unitRepository = unitRepository;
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
        ApartmentBlock block = blockRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Block not found"));
        boolean hasUnits = unitRepository.existsByBlockId(id);
        if (hasUnits) {
            throw new RuntimeException("Cannot delete block with assigned units");
        }

        blockRepository.delete(block);
    }


    @Override
    public ApartmentBlockResponseDto patchBlock(Long id, ApartmentBlockPatchDto dto) {

        try {
            ApartmentBlock block = blockRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Block not found"));

            // BLOCK NAME (with duplicate check)
            if (dto.getBlockName() != null) {
                if (!dto.getBlockName().equals(block.getBlockName())
                        && blockRepository.existsByBlockName(dto.getBlockName())) {
                    throw new RuntimeException("Block name already exists");
                }
                block.setBlockName(dto.getBlockName());
            }

            // DESCRIPTION
            if (dto.getDescription() != null) {
                block.setDescription(dto.getDescription());
            }
            // FLOORS
            if (dto.getFloors() != null) {
                block.setFloors(dto.getFloors());
            }
            if (dto.getFloors() != null && dto.getFloors() <= 0) {
                throw new RuntimeException("Floors must be greater than 0");
            }
            boolean hasUnits = unitRepository.existsByBlockId(id);

            if (hasUnits) {
                throw new RuntimeException("Cannot edit block with assigned units");
            }
            ApartmentBlock updated = blockRepository.save(block);

            return map(updated);
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }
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
