package com.hms.patient.service;

import com.hms.common.exception.BusinessException;
import com.hms.common.exception.ResourceNotFoundException;
import com.hms.patient.dto.PatientDto;
import com.hms.patient.entity.Patient;
import com.hms.patient.mapper.PatientMapper;
import com.hms.patient.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.Period;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class PatientService {

    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(PatientService.class);

    private final PatientRepository patientRepository;
    private final PatientMapper patientMapper;

    public PatientDto createPatient(PatientDto patientDto, String createdBy) {
        log.info("Creating new patient with UHID: {}", patientDto.getUhid());
        
        if (patientRepository.existsByUhid(patientDto.getUhid())) {
            throw new BusinessException("Patient with UHID " + patientDto.getUhid() + " already exists");
        }

        Optional<Patient> existingPatient = patientRepository.findByPhonePrimary(patientDto.getPhonePrimary());
        if (existingPatient.isPresent()) {
            throw new BusinessException("Patient with phone number " + patientDto.getPhonePrimary() + " already exists");
        }

        if (patientDto.getEmail() != null && !patientDto.getEmail().trim().isEmpty()) {
            Optional<Patient> existingEmailPatient = patientRepository.findByEmail(patientDto.getEmail());
            if (existingEmailPatient.isPresent()) {
                throw new BusinessException("Patient with email " + patientDto.getEmail() + " already exists");
            }
        }

        Patient patient = patientMapper.toEntity(patientDto);
        patient.setCreatedBy(createdBy);
        
        if (patient.getDateOfBirth() != null) {
            patient.setAgeYears((short) Period.between(patient.getDateOfBirth(), LocalDate.now()).getYears());
        }

        Patient savedPatient = patientRepository.save(patient);
        log.info("Patient created successfully with ID: {}", savedPatient.getId());
        
        return patientMapper.toDto(savedPatient);
    }

    @Transactional(readOnly = true)
    public PatientDto getPatientById(Long id) {
        log.info("Fetching patient with ID: {}", id);
        
        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Patient", "id", id));
                
        return patientMapper.toDto(patient);
    }

    @Transactional(readOnly = true)
    public PatientDto getPatientByUhid(String uhid) {
        log.info("Fetching patient with UHID: {}", uhid);
        
        Patient patient = patientRepository.findByUhid(uhid)
                .orElseThrow(() -> new ResourceNotFoundException("Patient", "uhid", uhid));
                
        return patientMapper.toDto(patient);
    }

    @Transactional(readOnly = true)
    public Page<PatientDto> searchPatients(String firstName, String lastName, String phone, String email, 
                                        int page, int size, String sortBy, String sortDir) {
        log.info("Searching patients with criteria - firstName: {}, lastName: {}, phone: {}, email: {}", 
                firstName, lastName, phone, email);
        
        Sort sort = sortDir.equalsIgnoreCase("desc") ? 
                Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page, size, sort);
        
        Page<Patient> patients = patientRepository.searchPatients(firstName, lastName, phone, email, pageable);
        
        return patients.map(patientMapper::toDto);
    }

    @Transactional(readOnly = true)
    public List<PatientDto> quickSearch(String searchTerm) {
        log.info("Quick searching patients with term: {}", searchTerm);
        
        List<Patient> patients = patientRepository.quickSearch(searchTerm);
        
        return patients.stream()
                .map(patientMapper::toDto)
                .toList();
    }

    public PatientDto updatePatient(Long id, PatientDto patientDto, String modifiedBy) {
        log.info("Updating patient with ID: {}", id);
        
        Patient existingPatient = patientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Patient", "id", id));

        if (!existingPatient.getUhid().equals(patientDto.getUhid()) && 
            patientRepository.existsByUhid(patientDto.getUhid())) {
            throw new BusinessException("Patient with UHID " + patientDto.getUhid() + " already exists");
        }

        if (!existingPatient.getPhonePrimary().equals(patientDto.getPhonePrimary())) {
            Optional<Patient> existingPhonePatient = patientRepository.findByPhonePrimary(patientDto.getPhonePrimary());
            if (existingPhonePatient.isPresent()) {
                throw new BusinessException("Patient with phone number " + patientDto.getPhonePrimary() + " already exists");
            }
        }

        if (patientDto.getEmail() != null && !patientDto.getEmail().trim().isEmpty() &&
            !patientDto.getEmail().equals(existingPatient.getEmail())) {
            Optional<Patient> existingEmailPatient = patientRepository.findByEmail(patientDto.getEmail());
            if (existingEmailPatient.isPresent()) {
                throw new BusinessException("Patient with email " + patientDto.getEmail() + " already exists");
            }
        }

        patientMapper.updateEntityFromDto(patientDto, existingPatient);
        existingPatient.setModifiedBy(modifiedBy);
        
        if (existingPatient.getDateOfBirth() != null) {
            existingPatient.setAgeYears((short) Period.between(existingPatient.getDateOfBirth(), LocalDate.now()).getYears());
        }

        Patient updatedPatient = patientRepository.save(existingPatient);
        log.info("Patient updated successfully with ID: {}", updatedPatient.getId());
        
        return patientMapper.toDto(updatedPatient);
    }

    public void deletePatient(Long id) {
        log.info("Deleting patient with ID: {}", id);
        
        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Patient", "id", id));
                
        patient.setActive(false);
        patientRepository.save(patient);
        
        log.info("Patient deactivated successfully with ID: {}", id);
    }

    @Transactional(readOnly = true)
    public List<PatientDto> getPatientsByDateOfBirthRange(LocalDate startDate, LocalDate endDate, 
                                                        com.hms.common.enums.GenderEnum gender) {
        log.info("Fetching patients born between {} and {} with gender: {}", startDate, endDate, gender);
        
        List<Patient> patients = patientRepository.findPatientsByDateOfBirthRange(startDate, endDate, gender);
        
        return patients.stream()
                .map(patientMapper::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<PatientDto> getPatientsByBloodGroup(com.hms.common.enums.BloodGroupEnum bloodGroup) {
        log.info("Fetching patients with blood group: {}", bloodGroup);
        
        List<Patient> patients = patientRepository.findPatientsByBloodGroup(bloodGroup);
        
        return patients.stream()
                .map(patientMapper::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public long getActivePatientsCount() {
        log.info("Counting active patients");
        
        return patientRepository.countActivePatients();
    }
}
