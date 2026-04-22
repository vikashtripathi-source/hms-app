package com.hms.reception.service;

import com.hms.common.dto.ApiResponse;
import com.hms.common.exception.ReceptionException;
import com.hms.common.exception.ValidationException;
import com.hms.common.exception.ResourceNotFoundException;
import com.hms.reception.dto.AppointmentQueueCreateDto;
import com.hms.reception.dto.AppointmentQueueDto;
import com.hms.reception.entity.AppointmentQueue;
import com.hms.reception.repository.AppointmentQueueRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class AppointmentQueueService {

    private final AppointmentQueueRepository appointmentQueueRepository;

    public ApiResponse<AppointmentQueueDto> addToQueue(AppointmentQueueCreateDto queueCreateDto, String createdBy) {
        log.info("Adding patient to appointment queue: {}", queueCreateDto.getPatientName());

        // Generate unique queue number
        String queueNumber = generateQueueNumber();

        AppointmentQueue appointmentQueue = AppointmentQueue.builder()
                .queueNumber(queueNumber)
                .patientId(queueCreateDto.getPatientId())
                .patientName(queueCreateDto.getPatientName())
                .departmentId(queueCreateDto.getDepartmentId())
                .departmentName(queueCreateDto.getDepartmentName())
                .doctorId(queueCreateDto.getDoctorId())
                .doctorName(queueCreateDto.getDoctorName())
                .appointmentType(queueCreateDto.getAppointmentType())
                .priority(queueCreateDto.getPriority())
                .status(AppointmentQueue.QueueStatus.WAITING)
                .scheduledTime(queueCreateDto.getScheduledTime())
                .arrivalTime(LocalDateTime.now())
                .notes(queueCreateDto.getNotes())
                .receptionistId(queueCreateDto.getReceptionistId())
                .receptionistName(queueCreateDto.getReceptionistName())
                .build();
        
        // Set inherited fields manually
        appointmentQueue.setCreatedBy(createdBy);
        appointmentQueue.setCreatedOn(LocalDateTime.now());

        AppointmentQueue savedQueue = appointmentQueueRepository.save(appointmentQueue);
        AppointmentQueueDto queueDto = mapToAppointmentQueueDto(savedQueue);

        log.info("Patient added to queue successfully with queue number: {}", queueNumber);
        return ApiResponse.success(queueDto, "Patient added to queue successfully");
    }

    public ApiResponse<AppointmentQueueDto> getQueueById(Long id) {
        log.info("Fetching queue entry with ID: {}", id);

        AppointmentQueue appointmentQueue = appointmentQueueRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Queue entry not found with ID: " + id));

        AppointmentQueueDto queueDto = mapToAppointmentQueueDto(appointmentQueue);
        return ApiResponse.success(queueDto, "Queue entry fetched successfully");
    }

    public ApiResponse<AppointmentQueueDto> getQueueByNumber(String queueNumber) {
        log.info("Fetching queue entry with number: {}", queueNumber);

        AppointmentQueue appointmentQueue = appointmentQueueRepository.findByQueueNumber(queueNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Queue entry not found with number: " + queueNumber));

        AppointmentQueueDto queueDto = mapToAppointmentQueueDto(appointmentQueue);
        return ApiResponse.success(queueDto, "Queue entry fetched successfully");
    }

    public ApiResponse<List<AppointmentQueueDto>> getQueueByPatient(Long patientId) {
        log.info("Fetching queue entries for patient: {}", patientId);

        List<AppointmentQueue> queueEntries = appointmentQueueRepository.findByPatientId(patientId);
        List<AppointmentQueueDto> queueDtos = queueEntries.stream()
                .map(this::mapToAppointmentQueueDto)
                .collect(Collectors.toList());

        return ApiResponse.success(queueDtos, "Queue entries fetched successfully");
    }

    public ApiResponse<List<AppointmentQueueDto>> getQueueByDepartment(Long departmentId) {
        log.info("Fetching queue entries for department: {}", departmentId);

        List<AppointmentQueue> queueEntries = appointmentQueueRepository.findByDepartmentId(departmentId);
        List<AppointmentQueueDto> queueDtos = queueEntries.stream()
                .map(this::mapToAppointmentQueueDto)
                .collect(Collectors.toList());

        return ApiResponse.success(queueDtos, "Queue entries fetched successfully");
    }

    public ApiResponse<List<AppointmentQueueDto>> getQueueByDoctor(Long doctorId) {
        log.info("Fetching queue entries for doctor: {}", doctorId);

        List<AppointmentQueue> queueEntries = appointmentQueueRepository.findByDoctorId(doctorId);
        List<AppointmentQueueDto> queueDtos = queueEntries.stream()
                .map(this::mapToAppointmentQueueDto)
                .collect(Collectors.toList());

        return ApiResponse.success(queueDtos, "Queue entries fetched successfully");
    }

    public ApiResponse<List<AppointmentQueueDto>> getWaitingQueue() {
        log.info("Fetching waiting queue");

        List<AppointmentQueue> queueEntries = appointmentQueueRepository.findWaitingQueueOrderByPriorityAndTime();
        List<AppointmentQueueDto> queueDtos = queueEntries.stream()
                .map(this::mapToAppointmentQueueDto)
                .collect(Collectors.toList());

        return ApiResponse.success(queueDtos, "Waiting queue fetched successfully");
    }

    public ApiResponse<List<AppointmentQueueDto>> getQueueByStatus(AppointmentQueue.QueueStatus status) {
        log.info("Fetching queue entries with status: {}", status);

        List<AppointmentQueue> queueEntries = appointmentQueueRepository.findByStatus(status);
        List<AppointmentQueueDto> queueDtos = queueEntries.stream()
                .map(this::mapToAppointmentQueueDto)
                .collect(Collectors.toList());

        return ApiResponse.success(queueDtos, "Queue entries fetched successfully");
    }

    public ApiResponse<List<AppointmentQueueDto>> getQueueByPriority(AppointmentQueue.Priority priority) {
        log.info("Fetching queue entries with priority: {}", priority);

        List<AppointmentQueue> queueEntries = appointmentQueueRepository.findByPriority(priority);
        List<AppointmentQueueDto> queueDtos = queueEntries.stream()
                .map(this::mapToAppointmentQueueDto)
                .collect(Collectors.toList());

        return ApiResponse.success(queueDtos, "Queue entries fetched successfully");
    }

    public ApiResponse<Page<AppointmentQueueDto>> getQueuePaginated(Pageable pageable) {
        log.info("Fetching paginated queue entries");

        Page<AppointmentQueue> queuePage = appointmentQueueRepository.findAll(pageable);
        Page<AppointmentQueueDto> queueDtoPage = queuePage.map(this::mapToAppointmentQueueDto);

        return ApiResponse.success(queueDtoPage, "Queue entries fetched successfully");
    }

    public ApiResponse<List<AppointmentQueueDto>> searchQueue(String keyword) {
        log.info("Searching queue entries with keyword: {}", keyword);

        List<AppointmentQueue> queueEntries = appointmentQueueRepository.findByPatientNameOrQueueNumberContaining(keyword, keyword);
        List<AppointmentQueueDto> queueDtos = queueEntries.stream()
                .map(this::mapToAppointmentQueueDto)
                .collect(Collectors.toList());

        return ApiResponse.success(queueDtos, "Queue entries searched successfully");
    }

    public ApiResponse<AppointmentQueueDto> startAppointment(Long id, String modifiedBy) {
        log.info("Starting appointment for queue entry: {}", id);

        AppointmentQueue appointmentQueue = appointmentQueueRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("AppointmentQueue", "id", id));

        if (appointmentQueue.getStatus() != AppointmentQueue.QueueStatus.WAITING) {
            throw ValidationException.invalidStatusTransition(appointmentQueue.getStatus().toString(), "IN_PROGRESS", "Appointment");
        }

        appointmentQueue.setStatus(AppointmentQueue.QueueStatus.IN_PROGRESS);
        appointmentQueue.setStartTime(LocalDateTime.now());
        appointmentQueue.setModifiedBy(modifiedBy);
        appointmentQueue.setModifiedOn(LocalDateTime.now());

        // Calculate waiting time
        if (appointmentQueue.getArrivalTime() != null) {
            long waitingMinutes = ChronoUnit.MINUTES.between(appointmentQueue.getArrivalTime(), appointmentQueue.getStartTime());
            appointmentQueue.setWaitingTimeMinutes((int) waitingMinutes);
        }

        AppointmentQueue updatedQueue = appointmentQueueRepository.save(appointmentQueue);
        AppointmentQueueDto queueDto = mapToAppointmentQueueDto(updatedQueue);

        log.info("Appointment started successfully for queue entry: {}", id);
        return ApiResponse.success(queueDto, "Appointment started successfully");
    }

    public ApiResponse<AppointmentQueueDto> completeAppointment(Long id, String modifiedBy) {
        log.info("Completing appointment for queue entry: {}", id);

        AppointmentQueue appointmentQueue = appointmentQueueRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("AppointmentQueue", "id", id));

        if (appointmentQueue.getStatus() != AppointmentQueue.QueueStatus.IN_PROGRESS) {
            throw ValidationException.invalidStatusTransition(appointmentQueue.getStatus().toString(), "COMPLETED", "Appointment");
        }

        appointmentQueue.setStatus(AppointmentQueue.QueueStatus.COMPLETED);
        appointmentQueue.setEndTime(LocalDateTime.now());
        appointmentQueue.setModifiedBy(modifiedBy);
        appointmentQueue.setModifiedOn(LocalDateTime.now());

        // Calculate consultation duration
        if (appointmentQueue.getStartTime() != null) {
            long durationMinutes = ChronoUnit.MINUTES.between(appointmentQueue.getStartTime(), appointmentQueue.getEndTime());
            appointmentQueue.setConsultationDurationMinutes((int) durationMinutes);
        }

        AppointmentQueue updatedQueue = appointmentQueueRepository.save(appointmentQueue);
        AppointmentQueueDto queueDto = mapToAppointmentQueueDto(updatedQueue);

        log.info("Appointment completed successfully for queue entry: {}", id);
        return ApiResponse.success(queueDto, "Appointment completed successfully");
    }

    public ApiResponse<AppointmentQueueDto> cancelAppointment(Long id, String modifiedBy) {
        log.info("Cancelling appointment for queue entry: {}", id);

        AppointmentQueue appointmentQueue = appointmentQueueRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("AppointmentQueue", "id", id));

        if (appointmentQueue.getStatus() == AppointmentQueue.QueueStatus.COMPLETED) {
            throw ValidationException.invalidStatusTransition(appointmentQueue.getStatus().toString(), "CANCELLED", "Appointment");
        }

        appointmentQueue.setStatus(AppointmentQueue.QueueStatus.CANCELLED);
        appointmentQueue.setModifiedBy(modifiedBy);
        appointmentQueue.setModifiedOn(LocalDateTime.now());

        AppointmentQueue updatedQueue = appointmentQueueRepository.save(appointmentQueue);
        AppointmentQueueDto queueDto = mapToAppointmentQueueDto(updatedQueue);

        log.info("Appointment cancelled successfully for queue entry: {}", id);
        return ApiResponse.success(queueDto, "Appointment cancelled successfully");
    }

    public ApiResponse<Long> getWaitingCountByDepartment(Long departmentId) {
        log.info("Counting waiting patients for department: {}", departmentId);

        Long count = appointmentQueueRepository.countWaitingByDepartment(departmentId);
        return ApiResponse.success(count, "Waiting count retrieved successfully");
    }

    public ApiResponse<Long> getWaitingCountByDoctor(Long doctorId) {
        log.info("Counting waiting patients for doctor: {}", doctorId);

        Long count = appointmentQueueRepository.countWaitingByDoctor(doctorId);
        return ApiResponse.success(count, "Waiting count retrieved successfully");
    }

    public ApiResponse<Double> getAverageWaitingTime() {
        log.info("Calculating average waiting time");

        Double averageTime = appointmentQueueRepository.getAverageWaitingTime();
        return ApiResponse.success(averageTime != null ? averageTime : 0.0, "Average waiting time retrieved successfully");
    }

    public ApiResponse<Double> getAverageConsultationDuration() {
        log.info("Calculating average consultation duration");

        Double averageDuration = appointmentQueueRepository.getAverageConsultationDuration();
        return ApiResponse.success(averageDuration != null ? averageDuration : 0.0, "Average consultation duration retrieved successfully");
    }

    public ApiResponse<List<AppointmentQueueDto>> getOverdueAppointments() {
        log.info("Fetching overdue appointments");

        List<AppointmentQueue> overdueAppointments = appointmentQueueRepository.findOverdueWaitingAppointments(LocalDateTime.now());
        List<AppointmentQueueDto> queueDtos = overdueAppointments.stream()
                .map(this::mapToAppointmentQueueDto)
                .collect(Collectors.toList());

        return ApiResponse.success(queueDtos, "Overdue appointments fetched successfully");
    }

    private String generateQueueNumber() {
        String prefix = "Q";
        String timestamp = String.valueOf(System.currentTimeMillis() % 100000);
        String random = UUID.randomUUID().toString().substring(0, 4).toUpperCase();
        return prefix + timestamp + random;
    }

    private AppointmentQueueDto mapToAppointmentQueueDto(AppointmentQueue appointmentQueue) {
        return AppointmentQueueDto.builder()
                .id(appointmentQueue.getId())
                .queueNumber(appointmentQueue.getQueueNumber())
                .patientId(appointmentQueue.getPatientId())
                .patientName(appointmentQueue.getPatientName())
                .departmentId(appointmentQueue.getDepartmentId())
                .departmentName(appointmentQueue.getDepartmentName())
                .doctorId(appointmentQueue.getDoctorId())
                .doctorName(appointmentQueue.getDoctorName())
                .appointmentType(appointmentQueue.getAppointmentType())
                .priority(appointmentQueue.getPriority())
                .status(appointmentQueue.getStatus())
                .scheduledTime(appointmentQueue.getScheduledTime())
                .arrivalTime(appointmentQueue.getArrivalTime())
                .startTime(appointmentQueue.getStartTime())
                .endTime(appointmentQueue.getEndTime())
                .waitingTimeMinutes(appointmentQueue.getWaitingTimeMinutes())
                .consultationDurationMinutes(appointmentQueue.getConsultationDurationMinutes())
                .notes(appointmentQueue.getNotes())
                .receptionistId(appointmentQueue.getReceptionistId())
                .receptionistName(appointmentQueue.getReceptionistName())
                .createdBy(appointmentQueue.getCreatedBy())
                .createdOn(appointmentQueue.getCreatedOn())
                .modifiedBy(appointmentQueue.getModifiedBy())
                .modifiedOn(appointmentQueue.getModifiedOn())
                .build();
    }
}
