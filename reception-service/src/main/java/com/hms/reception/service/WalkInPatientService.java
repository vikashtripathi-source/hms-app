package com.hms.reception.service;

import com.hms.common.dto.ApiResponse;
import com.hms.common.exception.ReceptionException;
import com.hms.common.exception.ValidationException;
import com.hms.common.exception.ResourceNotFoundException;
import com.hms.reception.dto.WalkInPatientCreateDto;
import com.hms.reception.dto.WalkInPatientDto;
import com.hms.reception.entity.WalkInPatient;
import com.hms.reception.repository.WalkInPatientRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class WalkInPatientService {

    private final WalkInPatientRepository walkInPatientRepository;

    public ApiResponse<WalkInPatientDto> registerWalkInPatient(WalkInPatientCreateDto walkInCreateDto, String createdBy) {
        log.info("Registering walk-in patient: {} {}", walkInCreateDto.getFirstName(), walkInCreateDto.getLastName());

        // Generate unique walk-in number
        String walkInNumber = generateWalkInNumber();

        WalkInPatient walkInPatient = WalkInPatient.builder()
                .walkInNumber(walkInNumber)
                .patientId(walkInCreateDto.getPatientId())
                .firstName(walkInCreateDto.getFirstName())
                .lastName(walkInCreateDto.getLastName())
                .phoneNumber(walkInCreateDto.getPhoneNumber())
                .email(walkInCreateDto.getEmail())
                .dateOfBirth(walkInCreateDto.getDateOfBirth())
                .gender(walkInCreateDto.getGender())
                .chiefComplaint(walkInCreateDto.getChiefComplaint())
                .symptoms(walkInCreateDto.getSymptoms())
                .severity(walkInCreateDto.getSeverity())
                .preferredDepartmentId(walkInCreateDto.getPreferredDepartmentId())
                .preferredDepartmentName(walkInCreateDto.getPreferredDepartmentName())
                .preferredDoctorId(walkInCreateDto.getPreferredDoctorId())
                .preferredDoctorName(walkInCreateDto.getPreferredDoctorName())
                .status(WalkInPatient.WalkInStatus.WAITING)
                .arrivalTime(LocalDateTime.now())
                .isNewPatient(walkInCreateDto.getIsNewPatient())
                .insuranceDetails(walkInCreateDto.getInsuranceDetails())
                .emergencyContactName(walkInCreateDto.getEmergencyContactName())
                .emergencyContactPhone(walkInCreateDto.getEmergencyContactPhone())
                .emergencyContactRelation(walkInCreateDto.getEmergencyContactRelation())
                .receptionistId(walkInCreateDto.getReceptionistId())
                .receptionistName(walkInCreateDto.getReceptionistName())
                .build();
        
        // Set inherited fields manually
        walkInPatient.setCreatedBy(createdBy);
        walkInPatient.setCreatedOn(LocalDateTime.now());

        WalkInPatient savedPatient = walkInPatientRepository.save(walkInPatient);
        WalkInPatientDto patientDto = mapToWalkInPatientDto(savedPatient);

        log.info("Walk-in patient registered successfully with number: {}", walkInNumber);
        return ApiResponse.success(patientDto, "Walk-in patient registered successfully");
    }

    public ApiResponse<WalkInPatientDto> getWalkInPatientById(Long id) {
        log.info("Fetching walk-in patient with ID: {}", id);

        WalkInPatient walkInPatient = walkInPatientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Walk-in patient not found with ID: " + id));

        WalkInPatientDto patientDto = mapToWalkInPatientDto(walkInPatient);
        return ApiResponse.success(patientDto, "Walk-in patient fetched successfully");
    }

    public ApiResponse<WalkInPatientDto> getWalkInPatientByNumber(String walkInNumber) {
        log.info("Fetching walk-in patient with number: {}", walkInNumber);

        WalkInPatient walkInPatient = walkInPatientRepository.findByWalkInNumber(walkInNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Walk-in patient not found with number: " + walkInNumber));

        WalkInPatientDto patientDto = mapToWalkInPatientDto(walkInPatient);
        return ApiResponse.success(patientDto, "Walk-in patient fetched successfully");
    }

    public ApiResponse<List<WalkInPatientDto>> getWalkInPatientsByPatientId(Long patientId) {
        log.info("Fetching walk-in records for patient: {}", patientId);

        List<WalkInPatient> walkInPatients = walkInPatientRepository.findByPatientId(patientId);
        List<WalkInPatientDto> patientDtos = walkInPatients.stream()
                .map(this::mapToWalkInPatientDto)
                .collect(Collectors.toList());

        return ApiResponse.success(patientDtos, "Walk-in records fetched successfully");
    }

    public ApiResponse<List<WalkInPatientDto>> getWaitingWalkInPatients() {
        log.info("Fetching waiting walk-in patients");

        List<WalkInPatient> waitingPatients = walkInPatientRepository.findWaitingQueueOrderBySeverityAndArrival();
        List<WalkInPatientDto> patientDtos = waitingPatients.stream()
                .map(this::mapToWalkInPatientDto)
                .collect(Collectors.toList());

        return ApiResponse.success(patientDtos, "Waiting walk-in patients fetched successfully");
    }

    public ApiResponse<List<WalkInPatientDto>> getWalkInPatientsByStatus(WalkInPatient.WalkInStatus status) {
        log.info("Fetching walk-in patients with status: {}", status);

        List<WalkInPatient> walkInPatients = walkInPatientRepository.findByStatus(status);
        List<WalkInPatientDto> patientDtos = walkInPatients.stream()
                .map(this::mapToWalkInPatientDto)
                .collect(Collectors.toList());

        return ApiResponse.success(patientDtos, "Walk-in patients fetched successfully");
    }

    public ApiResponse<List<WalkInPatientDto>> getWalkInPatientsBySeverity(WalkInPatient.Severity severity) {
        log.info("Fetching walk-in patients with severity: {}", severity);

        List<WalkInPatient> walkInPatients = walkInPatientRepository.findBySeverity(severity);
        List<WalkInPatientDto> patientDtos = walkInPatients.stream()
                .map(this::mapToWalkInPatientDto)
                .collect(Collectors.toList());

        return ApiResponse.success(patientDtos, "Walk-in patients fetched successfully");
    }

    public ApiResponse<List<WalkInPatientDto>> getWalkInPatientsByDepartment(Long departmentId) {
        log.info("Fetching walk-in patients for department: {}", departmentId);

        List<WalkInPatient> walkInPatients = walkInPatientRepository.findWaitingByDepartmentOrderBySeverity(departmentId);
        List<WalkInPatientDto> patientDtos = walkInPatients.stream()
                .map(this::mapToWalkInPatientDto)
                .collect(Collectors.toList());

        return ApiResponse.success(patientDtos, "Walk-in patients fetched successfully");
    }

    public ApiResponse<List<WalkInPatientDto>> getWalkInPatientsByDoctor(Long doctorId) {
        log.info("Fetching walk-in patients for doctor: {}", doctorId);

        List<WalkInPatient> walkInPatients = walkInPatientRepository.findWaitingByDoctorOrderBySeverity(doctorId);
        List<WalkInPatientDto> patientDtos = walkInPatients.stream()
                .map(this::mapToWalkInPatientDto)
                .collect(Collectors.toList());

        return ApiResponse.success(patientDtos, "Walk-in patients fetched successfully");
    }

    public ApiResponse<Page<WalkInPatientDto>> getWalkInPatientsPaginated(Pageable pageable) {
        log.info("Fetching paginated walk-in patients");

        Page<WalkInPatient> patientPage = walkInPatientRepository.findAll(pageable);
        Page<WalkInPatientDto> patientDtoPage = patientPage.map(this::mapToWalkInPatientDto);

        return ApiResponse.success(patientDtoPage, "Walk-in patients fetched successfully");
    }

    public ApiResponse<List<WalkInPatientDto>> searchWalkInPatients(String keyword) {
        log.info("Searching walk-in patients with keyword: {}", keyword);

        List<WalkInPatient> walkInPatients = walkInPatientRepository.findByNameOrWalkInNumberContaining(keyword, keyword, keyword);
        List<WalkInPatientDto> patientDtos = walkInPatients.stream()
                .map(this::mapToWalkInPatientDto)
                .collect(Collectors.toList());

        return ApiResponse.success(patientDtos, "Walk-in patients searched successfully");
    }

    public ApiResponse<WalkInPatientDto> updateTriageNotes(Long id, String triageNotes, Long triageNurseId, String triageNurseName, String modifiedBy) {
        log.info("Updating triage notes for walk-in patient: {}", id);

        WalkInPatient walkInPatient = walkInPatientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("WalkInPatient", "id", id));

        if (walkInPatient.getStatus() != WalkInPatient.WalkInStatus.WAITING) {
            throw ReceptionException.triageRequired(id);
        }

        walkInPatient.setStatus(WalkInPatient.WalkInStatus.TRIAGE);
        walkInPatient.setTriageNotes(triageNotes);
        walkInPatient.setTriageTime(LocalDateTime.now());
        walkInPatient.setTriageNurseId(triageNurseId);
        walkInPatient.setTriageNurseName(triageNurseName);
        walkInPatient.setModifiedBy(modifiedBy);
        walkInPatient.setModifiedOn(LocalDateTime.now());

        WalkInPatient updatedPatient = walkInPatientRepository.save(walkInPatient);
        WalkInPatientDto patientDto = mapToWalkInPatientDto(updatedPatient);

        log.info("Triage notes updated successfully for walk-in patient: {}", id);
        return ApiResponse.success(patientDto, "Triage notes updated successfully");
    }

    public ApiResponse<WalkInPatientDto> assignToDoctor(Long id, Long doctorId, String doctorName, String modifiedBy) {
        log.info("Assigning walk-in patient to doctor: {}", id);

        WalkInPatient walkInPatient = walkInPatientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("WalkInPatient", "id", id));

        if (walkInPatient.getStatus() != WalkInPatient.WalkInStatus.TRIAGE && walkInPatient.getStatus() != WalkInPatient.WalkInStatus.WAITING) {
            throw ValidationException.invalidStatusTransition(walkInPatient.getStatus().toString(), "ASSIGNED", "Walk-in patient");
        }

        walkInPatient.setStatus(WalkInPatient.WalkInStatus.ASSIGNED);
        walkInPatient.setPreferredDoctorId(doctorId);
        walkInPatient.setPreferredDoctorName(doctorName);
        walkInPatient.setAssignedTime(LocalDateTime.now());
        walkInPatient.setModifiedBy(modifiedBy);
        walkInPatient.setModifiedOn(LocalDateTime.now());

        // Calculate actual wait time
        if (walkInPatient.getArrivalTime() != null) {
            long waitMinutes = ChronoUnit.MINUTES.between(walkInPatient.getArrivalTime(), walkInPatient.getAssignedTime());
            walkInPatient.setActualWaitTimeMinutes((int) waitMinutes);
        }

        WalkInPatient updatedPatient = walkInPatientRepository.save(walkInPatient);
        WalkInPatientDto patientDto = mapToWalkInPatientDto(updatedPatient);

        log.info("Walk-in patient assigned to doctor successfully: {}", id);
        return ApiResponse.success(patientDto, "Patient assigned to doctor successfully");
    }

    public ApiResponse<WalkInPatientDto> startConsultation(Long id, String modifiedBy) {
        log.info("Starting consultation for walk-in patient: {}", id);

        WalkInPatient walkInPatient = walkInPatientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("WalkInPatient", "id", id));

        if (walkInPatient.getStatus() != WalkInPatient.WalkInStatus.ASSIGNED) {
            throw ValidationException.invalidStatusTransition(walkInPatient.getStatus().toString(), "IN_PROGRESS", "Walk-in patient");
        }

        walkInPatient.setStatus(WalkInPatient.WalkInStatus.IN_PROGRESS);
        walkInPatient.setModifiedBy(modifiedBy);
        walkInPatient.setModifiedOn(LocalDateTime.now());

        WalkInPatient updatedPatient = walkInPatientRepository.save(walkInPatient);
        WalkInPatientDto patientDto = mapToWalkInPatientDto(updatedPatient);

        log.info("Consultation started successfully for walk-in patient: {}", id);
        return ApiResponse.success(patientDto, "Consultation started successfully");
    }

    public ApiResponse<WalkInPatientDto> completeConsultation(Long id, String modifiedBy) {
        log.info("Completing consultation for walk-in patient: {}", id);

        WalkInPatient walkInPatient = walkInPatientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("WalkInPatient", "id", id));

        if (walkInPatient.getStatus() != WalkInPatient.WalkInStatus.IN_PROGRESS) {
            throw ValidationException.invalidStatusTransition(walkInPatient.getStatus().toString(), "COMPLETED", "Walk-in patient");
        }

        walkInPatient.setStatus(WalkInPatient.WalkInStatus.COMPLETED);
        walkInPatient.setCompletedTime(LocalDateTime.now());
        walkInPatient.setModifiedBy(modifiedBy);
        walkInPatient.setModifiedOn(LocalDateTime.now());

        WalkInPatient updatedPatient = walkInPatientRepository.save(walkInPatient);
        WalkInPatientDto patientDto = mapToWalkInPatientDto(updatedPatient);

        log.info("Consultation completed successfully for walk-in patient: {}", id);
        return ApiResponse.success(patientDto, "Consultation completed successfully");
    }

    public ApiResponse<WalkInPatientDto> cancelWalkIn(Long id, String modifiedBy) {
        log.info("Cancelling walk-in patient: {}", id);

        WalkInPatient walkInPatient = walkInPatientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("WalkInPatient", "id", id));

        if (walkInPatient.getStatus() == WalkInPatient.WalkInStatus.COMPLETED) {
            throw ValidationException.invalidStatusTransition(walkInPatient.getStatus().toString(), "CANCELLED", "Walk-in patient");
        }

        walkInPatient.setStatus(WalkInPatient.WalkInStatus.CANCELLED);
        walkInPatient.setModifiedBy(modifiedBy);
        walkInPatient.setModifiedOn(LocalDateTime.now());

        WalkInPatient updatedPatient = walkInPatientRepository.save(walkInPatient);
        WalkInPatientDto patientDto = mapToWalkInPatientDto(updatedPatient);

        log.info("Walk-in patient cancelled successfully: {}", id);
        return ApiResponse.success(patientDto, "Walk-in patient cancelled successfully");
    }

    public ApiResponse<Long> getWaitingCount() {
        log.info("Counting waiting walk-in patients");

        Long count = walkInPatientRepository.countWaitingPatients();
        return ApiResponse.success(count, "Waiting count retrieved successfully");
    }

    public ApiResponse<Long> getWaitingCountByDepartment(Long departmentId) {
        log.info("Counting waiting walk-in patients for department: {}", departmentId);

        Long count = walkInPatientRepository.countWaitingByDepartment(departmentId);
        return ApiResponse.success(count, "Waiting count retrieved successfully");
    }

    public ApiResponse<Long> getWaitingCountByDoctor(Long doctorId) {
        log.info("Counting waiting walk-in patients for doctor: {}", doctorId);

        Long count = walkInPatientRepository.countWaitingByDoctor(doctorId);
        return ApiResponse.success(count, "Waiting count retrieved successfully");
    }

    public ApiResponse<Double> getAverageWaitTime() {
        log.info("Calculating average wait time for walk-in patients");

        Double averageTime = walkInPatientRepository.getAverageActualWaitTime();
        return ApiResponse.success(averageTime != null ? averageTime : 0.0, "Average wait time retrieved successfully");
    }

    public ApiResponse<List<WalkInPatientDto>> getLongWaitingPatients(int thresholdMinutes) {
        log.info("Fetching long waiting patients (threshold: {} minutes)", thresholdMinutes);

        LocalDateTime threshold = LocalDateTime.now().minusMinutes(thresholdMinutes);
        List<WalkInPatient> longWaitingPatients = walkInPatientRepository.findLongWaitingPatients(threshold);
        List<WalkInPatientDto> patientDtos = longWaitingPatients.stream()
                .map(this::mapToWalkInPatientDto)
                .collect(Collectors.toList());

        return ApiResponse.success(patientDtos, "Long waiting patients fetched successfully");
    }

    private String generateWalkInNumber() {
        String prefix = "W";
        String year = String.valueOf(LocalDateTime.now().getYear()).substring(2);
        String sequence = String.format("%03d", (int) (Math.random() * 1000));
        return prefix + year + sequence;
    }

    private WalkInPatientDto mapToWalkInPatientDto(WalkInPatient walkInPatient) {
        return WalkInPatientDto.builder()
                .id(walkInPatient.getId())
                .walkInNumber(walkInPatient.getWalkInNumber())
                .patientId(walkInPatient.getPatientId())
                .firstName(walkInPatient.getFirstName())
                .lastName(walkInPatient.getLastName())
                .phoneNumber(walkInPatient.getPhoneNumber())
                .email(walkInPatient.getEmail())
                .dateOfBirth(walkInPatient.getDateOfBirth())
                .gender(walkInPatient.getGender())
                .chiefComplaint(walkInPatient.getChiefComplaint())
                .symptoms(walkInPatient.getSymptoms())
                .severity(walkInPatient.getSeverity())
                .preferredDepartmentId(walkInPatient.getPreferredDepartmentId())
                .preferredDepartmentName(walkInPatient.getPreferredDepartmentName())
                .preferredDoctorId(walkInPatient.getPreferredDoctorId())
                .preferredDoctorName(walkInPatient.getPreferredDoctorName())
                .status(walkInPatient.getStatus())
                .arrivalTime(walkInPatient.getArrivalTime())
                .triageTime(walkInPatient.getTriageTime())
                .assignedTime(walkInPatient.getAssignedTime())
                .completedTime(walkInPatient.getCompletedTime())
                .estimatedWaitTimeMinutes(walkInPatient.getEstimatedWaitTimeMinutes())
                .actualWaitTimeMinutes(walkInPatient.getActualWaitTimeMinutes())
                .triageNotes(walkInPatient.getTriageNotes())
                .triageNurseId(walkInPatient.getTriageNurseId())
                .triageNurseName(walkInPatient.getTriageNurseName())
                .receptionistId(walkInPatient.getReceptionistId())
                .receptionistName(walkInPatient.getReceptionistName())
                .isNewPatient(walkInPatient.getIsNewPatient())
                .insuranceDetails(walkInPatient.getInsuranceDetails())
                .emergencyContactName(walkInPatient.getEmergencyContactName())
                .emergencyContactPhone(walkInPatient.getEmergencyContactPhone())
                .emergencyContactRelation(walkInPatient.getEmergencyContactRelation())
                .createdBy(walkInPatient.getCreatedBy())
                .createdOn(walkInPatient.getCreatedOn())
                .modifiedBy(walkInPatient.getModifiedBy())
                .modifiedOn(walkInPatient.getModifiedOn())
                .build();
    }
}
