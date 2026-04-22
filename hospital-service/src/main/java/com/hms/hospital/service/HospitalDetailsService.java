package com.hms.hospital.service;

import com.hms.common.dto.ApiResponse;
import com.hms.common.exception.ValidationException;
import com.hms.common.exception.ResourceNotFoundException;
import com.hms.hospital.dto.HospitalDetailsCreateDto;
import com.hms.hospital.dto.HospitalDetailsDto;
import com.hms.hospital.dto.HospitalDetailsUpdateDto;
import com.hms.hospital.entity.HospitalDetails;
import com.hms.hospital.mapper.HospitalDetailsMapper;
import com.hms.hospital.repository.HospitalDetailsRepository;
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
public class HospitalDetailsService {

    private final HospitalDetailsRepository hospitalDetailsRepository;
    private final HospitalDetailsMapper hospitalDetailsMapper;

    public ApiResponse<HospitalDetailsDto> createHospital(HospitalDetailsCreateDto hospitalCreateDto, String createdBy) {
        log.info("Creating new hospital: {}", hospitalCreateDto.getHospitalName());

        if (hospitalDetailsRepository.existsByHuid(hospitalCreateDto.getHuid())) {
            throw ValidationException.duplicateValue("HUID", hospitalCreateDto.getHuid());
        }

        if (hospitalDetailsRepository.existsByHospitalName(hospitalCreateDto.getHospitalName())) {
            throw ValidationException.duplicateValue("hospital name", hospitalCreateDto.getHospitalName());
        }

        HospitalDetails hospital = hospitalDetailsMapper.toEntity(hospitalCreateDto);
        hospital.setCreatedBy(createdBy);

        HospitalDetails savedHospital = hospitalDetailsRepository.save(hospital);
        HospitalDetailsDto hospitalDto = hospitalDetailsMapper.toDto(savedHospital);

        log.info("Hospital created successfully with ID: {}", savedHospital.getId());
        return ApiResponse.success(hospitalDto, "Hospital created successfully");
    }

    public ApiResponse<HospitalDetailsDto> getHospitalById(Long id) {
        log.info("Fetching hospital with ID: {}", id);

        HospitalDetails hospital = hospitalDetailsRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Hospital not found with ID: " + id));

        HospitalDetailsDto hospitalDto = hospitalDetailsMapper.toDto(hospital);
        return ApiResponse.success(hospitalDto, "Hospital fetched successfully");
    }

    public ApiResponse<HospitalDetailsDto> getHospitalByHuid(String huid) {
        log.info("Fetching hospital with HUID: {}", huid);

        HospitalDetails hospital = hospitalDetailsRepository.findByHuid(huid)
                .orElseThrow(() -> new ResourceNotFoundException("Hospital not found with HUID: " + huid));

        HospitalDetailsDto hospitalDto = hospitalDetailsMapper.toDto(hospital);
        return ApiResponse.success(hospitalDto, "Hospital fetched successfully");
    }

    public ApiResponse<List<HospitalDetailsDto>> getAllHospitals() {
        log.info("Fetching all hospitals");

        List<HospitalDetails> hospitals = hospitalDetailsRepository.findAll();
        List<HospitalDetailsDto> hospitalDtos = hospitals.stream()
                .map(hospitalDetailsMapper::toDto)
                .collect(Collectors.toList());

        return ApiResponse.success(hospitalDtos, "Hospitals fetched successfully");
    }

    public ApiResponse<Page<HospitalDetailsDto>> getAllHospitals(Pageable pageable) {
        log.info("Fetching all hospitals with pagination");

        Page<HospitalDetails> hospitalPage = hospitalDetailsRepository.findAll(pageable);
        Page<HospitalDetailsDto> hospitalDtoPage = hospitalPage.map(hospitalDetailsMapper::toDto);

        return ApiResponse.success(hospitalDtoPage, "Hospitals fetched successfully");
    }

    public ApiResponse<List<HospitalDetailsDto>> getActiveHospitals() {
        log.info("Fetching all active hospitals");

        List<HospitalDetails> hospitals = hospitalDetailsRepository.findActiveHospitals();
        List<HospitalDetailsDto> hospitalDtos = hospitals.stream()
                .map(hospitalDetailsMapper::toDto)
                .collect(Collectors.toList());

        return ApiResponse.success(hospitalDtos, "Active hospitals fetched successfully");
    }

    public ApiResponse<List<HospitalDetailsDto>> searchHospitals(String keyword) {
        log.info("Searching hospitals with keyword: {}", keyword);

        List<HospitalDetails> hospitals = hospitalDetailsRepository.findByNameOrShortNameContaining(keyword, keyword);
        List<HospitalDetailsDto> hospitalDtos = hospitals.stream()
                .map(hospitalDetailsMapper::toDto)
                .collect(Collectors.toList());

        return ApiResponse.success(hospitalDtos, "Hospitals searched successfully");
    }

    public ApiResponse<List<HospitalDetailsDto>> getHospitalsByEstablishedYear(Integer year) {
        log.info("Fetching hospitals established in year: {}", year);

        List<HospitalDetails> hospitals = hospitalDetailsRepository.findByEstablishedYear(year);
        List<HospitalDetailsDto> hospitalDtos = hospitals.stream()
                .map(hospitalDetailsMapper::toDto)
                .collect(Collectors.toList());

        return ApiResponse.success(hospitalDtos, "Hospitals fetched successfully");
    }

    public ApiResponse<HospitalDetailsDto> updateHospital(Long id, HospitalDetailsUpdateDto hospitalUpdateDto, String modifiedBy) {
        log.info("Updating hospital with ID: {}", id);

        HospitalDetails existingHospital = hospitalDetailsRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Hospital", "id", id));

        if (!existingHospital.getHospitalName().equals(hospitalUpdateDto.getHospitalName()) &&
            hospitalDetailsRepository.existsByHospitalName(hospitalUpdateDto.getHospitalName())) {
            throw ValidationException.duplicateValue("hospital name", hospitalUpdateDto.getHospitalName());
        }

        hospitalDetailsMapper.updateEntityFromDto(hospitalUpdateDto, existingHospital);
        existingHospital.setModifiedBy(modifiedBy);

        HospitalDetails updatedHospital = hospitalDetailsRepository.save(existingHospital);
        HospitalDetailsDto hospitalDto = hospitalDetailsMapper.toDto(updatedHospital);

        log.info("Hospital updated successfully with ID: {}", updatedHospital.getId());
        return ApiResponse.success(hospitalDto, "Hospital updated successfully");
    }

    public ApiResponse<Void> deleteHospital(Long id) {
        log.info("Deleting hospital with ID: {}", id);

        HospitalDetails hospital = hospitalDetailsRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Hospital", "id", id));

        hospitalDetailsRepository.delete(hospital);

        log.info("Hospital deleted successfully with ID: {}", id);
        return ApiResponse.success(null, "Hospital deleted successfully");
    }

    public ApiResponse<Void> softDeleteHospital(Long id, String modifiedBy) {
        log.info("Soft deleting hospital with ID: {}", id);

        HospitalDetails hospital = hospitalDetailsRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Hospital not found with ID: " + id));

        hospital.setActive(false);
        hospital.setModifiedBy(modifiedBy);

        hospitalDetailsRepository.save(hospital);

        log.info("Hospital soft deleted successfully with ID: {}", id);
        return ApiResponse.success(null, "Hospital soft deleted successfully");
    }
}
