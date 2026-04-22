package com.hms.hospital.service;

import com.hms.common.dto.ApiResponse;
import com.hms.common.exception.BusinessException;
import com.hms.common.exception.ResourceNotFoundException;
import com.hms.hospital.dto.BedDetailsCreateDto;
import com.hms.hospital.dto.BedDetailsDto;
import com.hms.hospital.dto.BedDetailsUpdateDto;
import com.hms.hospital.entity.BedDetails;
import com.hms.hospital.mapper.BedDetailsMapper;
import com.hms.hospital.repository.BedDetailsRepository;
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
public class BedDetailsService {

    private final BedDetailsRepository bedDetailsRepository;
    private final BedDetailsMapper bedDetailsMapper;

    public ApiResponse<BedDetailsDto> createBed(BedDetailsCreateDto bedCreateDto, String createdBy) {
        log.info("Creating new bed: {}", bedCreateDto.getBedNumber());

        if (bedDetailsRepository.findByWardRoomIdAndBedNumber(bedCreateDto.getWardRoomId(), bedCreateDto.getBedNumber()).isPresent()) {
            throw new BusinessException("Bed with number '" + bedCreateDto.getBedNumber() + "' already exists in this ward room");
        }

        BedDetails bed = bedDetailsMapper.toEntity(bedCreateDto);
        bed.setCreatedBy(createdBy);

        BedDetails savedBed = bedDetailsRepository.save(bed);
        BedDetailsDto bedDto = bedDetailsMapper.toDto(savedBed);

        log.info("Bed created successfully with ID: {}", savedBed.getId());
        return ApiResponse.success(bedDto, "Bed created successfully");
    }

    public ApiResponse<BedDetailsDto> getBedById(Long id) {
        log.info("Fetching bed with ID: {}", id);

        BedDetails bed = bedDetailsRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Bed not found with ID: " + id));

        BedDetailsDto bedDto = bedDetailsMapper.toDto(bed);
        return ApiResponse.success(bedDto, "Bed fetched successfully");
    }

    public ApiResponse<BedDetailsDto> getBedByNumber(String bedNumber) {
        log.info("Fetching bed with number: {}", bedNumber);

        BedDetails bed = bedDetailsRepository.findByBedNumber(bedNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Bed not found with number: " + bedNumber));

        BedDetailsDto bedDto = bedDetailsMapper.toDto(bed);
        return ApiResponse.success(bedDto, "Bed fetched successfully");
    }

    public ApiResponse<List<BedDetailsDto>> getAllBeds() {
        log.info("Fetching all beds");

        List<BedDetails> beds = bedDetailsRepository.findAll();
        List<BedDetailsDto> bedDtos = beds.stream()
                .map(bedDetailsMapper::toDto)
                .collect(Collectors.toList());

        return ApiResponse.success(bedDtos, "Beds fetched successfully");
    }

    public ApiResponse<Page<BedDetailsDto>> getAllBeds(Pageable pageable) {
        log.info("Fetching all beds with pagination");

        Page<BedDetails> bedPage = bedDetailsRepository.findAll(pageable);
        Page<BedDetailsDto> bedDtoPage = bedPage.map(bedDetailsMapper::toDto);

        return ApiResponse.success(bedDtoPage, "Beds fetched successfully");
    }

    public ApiResponse<List<BedDetailsDto>> getActiveBeds() {
        log.info("Fetching all active beds");

        List<BedDetails> beds = bedDetailsRepository.findActiveBeds();
        List<BedDetailsDto> bedDtos = beds.stream()
                .map(bedDetailsMapper::toDto)
                .collect(Collectors.toList());

        return ApiResponse.success(bedDtos, "Active beds fetched successfully");
    }

    public ApiResponse<List<BedDetailsDto>> getBedsByWardRoom(Integer wardRoomId) {
        log.info("Fetching beds for ward room: {}", wardRoomId);

        List<BedDetails> beds = bedDetailsRepository.findByWardRoomId(wardRoomId);
        List<BedDetailsDto> bedDtos = beds.stream()
                .map(bedDetailsMapper::toDto)
                .collect(Collectors.toList());

        return ApiResponse.success(bedDtos, "Beds fetched successfully");
    }

    public ApiResponse<List<BedDetailsDto>> getBedsByStatus(BedDetails.BedStatusEnum bedStatus) {
        log.info("Fetching beds with status: {}", bedStatus);

        List<BedDetails> beds = bedDetailsRepository.findByBedStatus(bedStatus);
        List<BedDetailsDto> bedDtos = beds.stream()
                .map(bedDetailsMapper::toDto)
                .collect(Collectors.toList());

        return ApiResponse.success(bedDtos, "Beds fetched successfully");
    }

    public ApiResponse<List<BedDetailsDto>> getBedsByWardRoomAndStatus(Integer wardRoomId, BedDetails.BedStatusEnum bedStatus) {
        log.info("Fetching beds for ward room: {} with status: {}", wardRoomId, bedStatus);

        List<BedDetails> beds = bedDetailsRepository.findByWardRoomIdAndBedStatus(wardRoomId, bedStatus);
        List<BedDetailsDto> bedDtos = beds.stream()
                .map(bedDetailsMapper::toDto)
                .collect(Collectors.toList());

        return ApiResponse.success(bedDtos, "Beds fetched successfully");
    }

    public ApiResponse<List<BedDetailsDto>> searchBeds(String keyword) {
        log.info("Searching beds with keyword: {}", keyword);

        List<BedDetails> beds = bedDetailsRepository.findByBedNumberContaining(keyword);
        List<BedDetailsDto> bedDtos = beds.stream()
                .map(bedDetailsMapper::toDto)
                .collect(Collectors.toList());

        return ApiResponse.success(bedDtos, "Beds searched successfully");
    }

    public ApiResponse<Long> getActiveBedsCount() {
        log.info("Counting active beds");

        Long count = bedDetailsRepository.countActiveBeds();
        return ApiResponse.success(count, "Active beds count retrieved successfully");
    }

    public ApiResponse<Long> getBedsCountByStatus(BedDetails.BedStatusEnum bedStatus) {
        log.info("Counting beds with status: {}", bedStatus);

        Long count = bedDetailsRepository.countActiveBedsByStatus(bedStatus);
        return ApiResponse.success(count, "Beds count retrieved successfully");
    }

    public ApiResponse<Long> getBedsCountByWardRoom(Integer wardRoomId) {
        log.info("Counting beds for ward room: {}", wardRoomId);

        Long count = bedDetailsRepository.countActiveBedsByWardRoomId(wardRoomId);
        return ApiResponse.success(count, "Beds count retrieved successfully");
    }

    public ApiResponse<BedDetailsDto> updateBed(Long id, BedDetailsUpdateDto bedUpdateDto, String modifiedBy) {
        log.info("Updating bed with ID: {}", id);

        BedDetails existingBed = bedDetailsRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Bed not found with ID: " + id));

        if (!existingBed.getBedNumber().equals(bedUpdateDto.getBedNumber()) ||
            !existingBed.getWardRoomId().equals(bedUpdateDto.getWardRoomId())) {
            
            if (bedDetailsRepository.findByWardRoomIdAndBedNumber(bedUpdateDto.getWardRoomId(), bedUpdateDto.getBedNumber()).isPresent()) {
                throw new BusinessException("Bed with number '" + bedUpdateDto.getBedNumber() + "' already exists in this ward room");
            }
        }

        bedDetailsMapper.updateEntityFromDto(bedUpdateDto, existingBed);
        existingBed.setModifiedBy(modifiedBy);

        BedDetails updatedBed = bedDetailsRepository.save(existingBed);
        BedDetailsDto bedDto = bedDetailsMapper.toDto(updatedBed);

        log.info("Bed updated successfully with ID: {}", updatedBed.getId());
        return ApiResponse.success(bedDto, "Bed updated successfully");
    }

    public ApiResponse<Void> deleteBed(Long id) {
        log.info("Deleting bed with ID: {}", id);

        BedDetails bed = bedDetailsRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Bed not found with ID: " + id));

        bedDetailsRepository.delete(bed);

        log.info("Bed deleted successfully with ID: {}", id);
        return ApiResponse.success(null, "Bed deleted successfully");
    }

    public ApiResponse<Void> softDeleteBed(Long id, String modifiedBy) {
        log.info("Soft deleting bed with ID: {}", id);

        BedDetails bed = bedDetailsRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Bed not found with ID: " + id));

        bed.setIsActive(false);
        bed.setModifiedBy(modifiedBy);

        bedDetailsRepository.save(bed);

        log.info("Bed soft deleted successfully with ID: {}", id);
        return ApiResponse.success(null, "Bed soft deleted successfully");
    }
}
