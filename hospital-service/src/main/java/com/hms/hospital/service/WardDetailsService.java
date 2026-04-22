package com.hms.hospital.service;

import com.hms.common.dto.ApiResponse;
import com.hms.common.exception.BusinessException;
import com.hms.common.exception.ResourceNotFoundException;
import com.hms.hospital.dto.WardDetailsCreateDto;
import com.hms.hospital.dto.WardDetailsDto;
import com.hms.hospital.dto.WardDetailsUpdateDto;
import com.hms.hospital.entity.WardDetails;
import com.hms.hospital.mapper.WardDetailsMapper;
import com.hms.hospital.repository.WardDetailsRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class WardDetailsService {

    private final WardDetailsRepository wardDetailsRepository;
    private final WardDetailsMapper wardDetailsMapper;

    public ApiResponse<WardDetailsDto> createWard(WardDetailsCreateDto wardCreateDto, String createdBy) {
        log.info("Creating new ward: {}", wardCreateDto.getWardNumber());

        if (wardDetailsRepository.existsByWardNumber(wardCreateDto.getWardNumber())) {
            throw new BusinessException("Ward with number '" + wardCreateDto.getWardNumber() + "' already exists");
        }

        WardDetails ward = wardDetailsMapper.toEntity(wardCreateDto);
        ward.setCreatedBy(createdBy);

        WardDetails savedWard = wardDetailsRepository.save(ward);
        WardDetailsDto wardDto = wardDetailsMapper.toDto(savedWard);

        log.info("Ward created successfully with ID: {}", savedWard.getId());
        return ApiResponse.success(wardDto, "Ward created successfully");
    }

    public ApiResponse<WardDetailsDto> getWardById(Long id) {
        log.info("Fetching ward with ID: {}", id);

        WardDetails ward = wardDetailsRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ward not found with ID: " + id));

        WardDetailsDto wardDto = wardDetailsMapper.toDto(ward);
        return ApiResponse.success(wardDto, "Ward fetched successfully");
    }

    public ApiResponse<WardDetailsDto> getWardByNumber(String wardNumber) {
        log.info("Fetching ward with number: {}", wardNumber);

        WardDetails ward = wardDetailsRepository.findByWardNumber(wardNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Ward not found with number: " + wardNumber));

        WardDetailsDto wardDto = wardDetailsMapper.toDto(ward);
        return ApiResponse.success(wardDto, "Ward fetched successfully");
    }

    public ApiResponse<List<WardDetailsDto>> getAllWards() {
        log.info("Fetching all wards");

        List<WardDetails> wards = wardDetailsRepository.findAll();
        List<WardDetailsDto> wardDtos = wards.stream()
                .map(wardDetailsMapper::toDto)
                .collect(Collectors.toList());

        return ApiResponse.success(wardDtos, "Wards fetched successfully");
    }

    public ApiResponse<Page<WardDetailsDto>> getAllWards(Pageable pageable) {
        log.info("Fetching all wards with pagination");

        Page<WardDetails> wardPage = wardDetailsRepository.findAll(pageable);
        Page<WardDetailsDto> wardDtoPage = wardPage.map(wardDetailsMapper::toDto);

        return ApiResponse.success(wardDtoPage, "Wards fetched successfully");
    }

    public ApiResponse<List<WardDetailsDto>> getActiveWards() {
        log.info("Fetching all active wards");

        List<WardDetails> wards = wardDetailsRepository.findActiveWards();
        List<WardDetailsDto> wardDtos = wards.stream()
                .map(wardDetailsMapper::toDto)
                .collect(Collectors.toList());

        return ApiResponse.success(wardDtos, "Active wards fetched successfully");
    }

    public ApiResponse<List<WardDetailsDto>> searchWards(String keyword) {
        log.info("Searching wards with keyword: {}", keyword);

        List<WardDetails> wards = wardDetailsRepository.findByNameOrNumberContaining(keyword, keyword);
        List<WardDetailsDto> wardDtos = wards.stream()
                .map(wardDetailsMapper::toDto)
                .collect(Collectors.toList());

        return ApiResponse.success(wardDtos, "Wards searched successfully");
    }

    public ApiResponse<List<WardDetailsDto>> getWardsByType(WardDetails.WardTypeEnum wardType) {
        log.info("Fetching wards by type: {}", wardType);

        List<WardDetails> wards = wardDetailsRepository.findByWardType(wardType);
        List<WardDetailsDto> wardDtos = wards.stream()
                .map(wardDetailsMapper::toDto)
                .collect(Collectors.toList());

        return ApiResponse.success(wardDtos, "Wards fetched successfully");
    }

    public ApiResponse<List<WardDetailsDto>> getWardsByFloor(Short floorNumber) {
        log.info("Fetching wards on floor: {}", floorNumber);

        List<WardDetails> wards = wardDetailsRepository.findByFloorNumber(floorNumber);
        List<WardDetailsDto> wardDtos = wards.stream()
                .map(wardDetailsMapper::toDto)
                .collect(Collectors.toList());

        return ApiResponse.success(wardDtos, "Wards fetched successfully");
    }

    public ApiResponse<List<WardDetailsDto>> getWardsByBedCapacity(Integer minBeds, Integer maxBeds) {
        log.info("Fetching wards with bed capacity between {} and {}", minBeds, maxBeds);

        List<WardDetails> wards = wardDetailsRepository.findByTotalBedsBetween(minBeds, maxBeds);
        List<WardDetailsDto> wardDtos = wards.stream()
                .map(wardDetailsMapper::toDto)
                .collect(Collectors.toList());

        return ApiResponse.success(wardDtos, "Wards fetched successfully");
    }

    public ApiResponse<Long> getActiveWardsCount() {
        log.info("Counting active wards");

        Long count = wardDetailsRepository.countActiveWards();
        return ApiResponse.success(count, "Active wards count retrieved successfully");
    }

    public ApiResponse<Integer> getTotalBedCapacity() {
        log.info("Calculating total bed capacity");

        Integer totalCapacity = wardDetailsRepository.getTotalBedCapacity();
        return ApiResponse.success(totalCapacity, "Total bed capacity retrieved successfully");
    }

    public ApiResponse<WardDetailsDto> updateWard(Long id, WardDetailsUpdateDto wardUpdateDto, String modifiedBy) {
        log.info("Updating ward with ID: {}", id);

        WardDetails existingWard = wardDetailsRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ward not found with ID: " + id));

        if (!existingWard.getWardNumber().equals(wardUpdateDto.getWardNumber()) &&
            wardDetailsRepository.existsByWardNumber(wardUpdateDto.getWardNumber())) {
            throw new BusinessException("Ward with number '" + wardUpdateDto.getWardNumber() + "' already exists");
        }

        wardDetailsMapper.updateEntityFromDto(wardUpdateDto, existingWard);
        existingWard.setModifiedBy(modifiedBy);

        WardDetails updatedWard = wardDetailsRepository.save(existingWard);
        WardDetailsDto wardDto = wardDetailsMapper.toDto(updatedWard);

        log.info("Ward updated successfully with ID: {}", updatedWard.getId());
        return ApiResponse.success(wardDto, "Ward updated successfully");
    }

    public ApiResponse<Void> deleteWard(Long id) {
        log.info("Deleting ward with ID: {}", id);

        WardDetails ward = wardDetailsRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ward not found with ID: " + id));

        wardDetailsRepository.delete(ward);

        log.info("Ward deleted successfully with ID: {}", id);
        return ApiResponse.success(null, "Ward deleted successfully");
    }

    public ApiResponse<Void> softDeleteWard(Long id, String modifiedBy) {
        log.info("Soft deleting ward with ID: {}", id);

        WardDetails ward = wardDetailsRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ward not found with ID: " + id));

        ward.setActive(false);
        ward.setModifiedBy(modifiedBy);

        wardDetailsRepository.save(ward);

        log.info("Ward soft deleted successfully with ID: {}", id);
        return ApiResponse.success(null, "Ward soft deleted successfully");
    }
}
