package com.hms.staff.service;

import com.hms.common.exception.BusinessException;
import com.hms.common.exception.ResourceNotFoundException;
import com.hms.staff.dto.StaffProfessionalDetailsDto;
import com.hms.staff.entity.StaffProfessionalDetails;
import com.hms.staff.mapper.StaffProfessionalDetailsMapper;
import com.hms.staff.repository.StaffProfessionalDetailsRepository;
import com.hms.staff.repository.StaffRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class StaffProfessionalDetailsService {

    private final StaffProfessionalDetailsRepository professionalDetailsRepository;
    private final StaffProfessionalDetailsMapper professionalDetailsMapper;
    private final StaffRepository staffRepository;

    public StaffProfessionalDetailsDto createProfessionalDetails(StaffProfessionalDetailsDto professionalDetailsDto, String createdBy) {
        log.info("Creating professional details for staff ID: {}", professionalDetailsDto.getStaffId());
        
        if (!staffRepository.existsById(professionalDetailsDto.getStaffId().longValue())) {
            throw new ResourceNotFoundException("Staff", "id", professionalDetailsDto.getStaffId());
        }

        if (professionalDetailsRepository.findByStaffId(professionalDetailsDto.getStaffId()).isPresent()) {
            throw new BusinessException("Professional details already exist for staff ID: " + professionalDetailsDto.getStaffId());
        }

        if (professionalDetailsDto.getRegistrationNumber() != null && 
            professionalDetailsRepository.existsByRegistrationNumber(professionalDetailsDto.getRegistrationNumber())) {
            throw new BusinessException("Registration number " + professionalDetailsDto.getRegistrationNumber() + " already exists");
        }

        StaffProfessionalDetails professionalDetails = professionalDetailsMapper.toEntity(professionalDetailsDto);
        professionalDetails.setCreatedBy(createdBy);

        StaffProfessionalDetails savedDetails = professionalDetailsRepository.save(professionalDetails);
        log.info("Professional details created successfully with ID: {}", savedDetails.getId());
        
        return professionalDetailsMapper.toDto(savedDetails);
    }

    @Transactional(readOnly = true)
    public StaffProfessionalDetailsDto getProfessionalDetailsById(Long id) {
        log.info("Fetching professional details with ID: {}", id);
        
        StaffProfessionalDetails professionalDetails = professionalDetailsRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Staff Professional Details", "id", id));
                
        return professionalDetailsMapper.toDto(professionalDetails);
    }

    @Transactional(readOnly = true)
    public StaffProfessionalDetailsDto getProfessionalDetailsByStaffId(Integer staffId) {
        log.info("Fetching professional details for staff ID: {}", staffId);
        
        StaffProfessionalDetails professionalDetails = professionalDetailsRepository.findByStaffId(staffId)
                .orElseThrow(() -> new ResourceNotFoundException("Staff Professional Details", "staffId", staffId));
                
        return professionalDetailsMapper.toDto(professionalDetails);
    }

    @Transactional(readOnly = true)
    public List<StaffProfessionalDetailsDto> getProfessionalDetailsBySpecialisation(String specialisation) {
        log.info("Fetching professional details by specialisation: {}", specialisation);
        
        List<StaffProfessionalDetails> professionalDetails = professionalDetailsRepository.findBySpecialisationContainingIgnoreCase(specialisation);
        
        return professionalDetails.stream()
                .map(professionalDetailsMapper::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<StaffProfessionalDetailsDto> getProfessionalDetailsByMedicalCouncil(String medicalCouncilName) {
        log.info("Fetching professional details by medical council: {}", medicalCouncilName);
        
        List<StaffProfessionalDetails> professionalDetails = professionalDetailsRepository.findByMedicalCouncilNameContainingIgnoreCase(medicalCouncilName);
        
        return professionalDetails.stream()
                .map(professionalDetailsMapper::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<StaffProfessionalDetailsDto> getProfessionalDetailsByQualification(String qualification) {
        log.info("Fetching professional details by qualification: {}", qualification);
        
        List<StaffProfessionalDetails> professionalDetails = professionalDetailsRepository.findByPrimaryQualification(qualification);
        
        return professionalDetails.stream()
                .map(professionalDetailsMapper::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<StaffProfessionalDetailsDto> getProfessionalDetailsByExperience(java.math.BigDecimal minExperience) {
        log.info("Fetching professional details with minimum experience: {}", minExperience);
        
        List<StaffProfessionalDetails> professionalDetails = professionalDetailsRepository.findStaffByMinimumExperience(minExperience);
        
        return professionalDetails.stream()
                .map(professionalDetailsMapper::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<StaffProfessionalDetailsDto> getExpiredRegistrations() {
        log.info("Fetching professional details with expired registrations");
        
        List<StaffProfessionalDetails> professionalDetails = professionalDetailsRepository.findExpiredRegistrations(java.time.LocalDate.now());
        
        return professionalDetails.stream()
                .map(professionalDetailsMapper::toDto)
                .toList();
    }

    public StaffProfessionalDetailsDto updateProfessionalDetails(Long id, StaffProfessionalDetailsDto professionalDetailsDto, String modifiedBy) {
        log.info("Updating professional details with ID: {}", id);
        
        StaffProfessionalDetails existingDetails = professionalDetailsRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Staff Professional Details", "id", id));

        if (!existingDetails.getStaffId().equals(professionalDetailsDto.getStaffId()) && 
            !staffRepository.existsById(professionalDetailsDto.getStaffId().longValue())) {
            throw new ResourceNotFoundException("Staff", "id", professionalDetailsDto.getStaffId());
        }

        if (professionalDetailsDto.getRegistrationNumber() != null && 
            !professionalDetailsDto.getRegistrationNumber().equals(existingDetails.getRegistrationNumber()) &&
            professionalDetailsRepository.existsByRegistrationNumber(professionalDetailsDto.getRegistrationNumber())) {
            throw new BusinessException("Registration number " + professionalDetailsDto.getRegistrationNumber() + " already exists");
        }

        professionalDetailsMapper.updateEntityFromDto(professionalDetailsDto, existingDetails);
        existingDetails.setModifiedBy(modifiedBy);

        StaffProfessionalDetails updatedDetails = professionalDetailsRepository.save(existingDetails);
        log.info("Professional details updated successfully with ID: {}", updatedDetails.getId());
        
        return professionalDetailsMapper.toDto(updatedDetails);
    }

    public void deleteProfessionalDetails(Long id) {
        log.info("Deleting professional details with ID: {}", id);
        
        StaffProfessionalDetails professionalDetails = professionalDetailsRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Staff Professional Details", "id", id));
                
        professionalDetailsRepository.delete(professionalDetails);
        
        log.info("Professional details deleted successfully with ID: {}", id);
    }
}
