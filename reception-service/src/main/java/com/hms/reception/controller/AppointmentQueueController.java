package com.hms.reception.controller;

import com.hms.common.dto.ApiResponse;
import com.hms.reception.dto.AppointmentQueueCreateDto;
import com.hms.reception.dto.AppointmentQueueDto;
import com.hms.reception.entity.AppointmentQueue;
import com.hms.reception.service.AppointmentQueueService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/appointment-queue")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Appointment Queue Management", description = "APIs for managing appointment queues")
@SecurityRequirement(name = "Bearer Authentication")
public class AppointmentQueueController {

    private final AppointmentQueueService appointmentQueueService;

    @Operation(summary = "Add patient to appointment queue", description = "Adds a patient to the appointment queue")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "201", description = "Patient added to queue successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid input"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @PostMapping
    @PreAuthorize("hasAuthority('APPOINTMENT_QUEUE_CREATE')")
    public ResponseEntity<ApiResponse<AppointmentQueueDto>> addToQueue(
            @Valid @RequestBody AppointmentQueueCreateDto queueCreateDto,
            @RequestHeader(value = "X-User-Id", defaultValue = "system") String userId) {
        
        log.info("Adding patient to appointment queue: {}", queueCreateDto.getPatientName());
        ApiResponse<AppointmentQueueDto> response = appointmentQueueService.addToQueue(queueCreateDto, userId);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @Operation(summary = "Get queue entry by ID", description = "Retrieves queue entry details by its ID")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Queue entry found"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Queue entry not found"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('APPOINTMENT_QUEUE_READ')")
    public ResponseEntity<ApiResponse<AppointmentQueueDto>> getQueueById(
            @Parameter(description = "Queue entry ID") @PathVariable Long id) {
        
        log.info("Fetching queue entry with ID: {}", id);
        ApiResponse<AppointmentQueueDto> response = appointmentQueueService.getQueueById(id);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get queue entry by number", description = "Retrieves queue entry details by its queue number")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Queue entry found"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Queue entry not found"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @GetMapping("/number/{queueNumber}")
    @PreAuthorize("hasAuthority('APPOINTMENT_QUEUE_READ')")
    public ResponseEntity<ApiResponse<AppointmentQueueDto>> getQueueByNumber(
            @Parameter(description = "Queue number") @PathVariable String queueNumber) {
        
        log.info("Fetching queue entry with number: {}", queueNumber);
        ApiResponse<AppointmentQueueDto> response = appointmentQueueService.getQueueByNumber(queueNumber);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get queue by patient", description = "Retrieves queue entries for a specific patient")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Queue entries retrieved successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @GetMapping("/patient/{patientId}")
    @PreAuthorize("hasAuthority('APPOINTMENT_QUEUE_READ')")
    public ResponseEntity<ApiResponse<List<AppointmentQueueDto>>> getQueueByPatient(
            @Parameter(description = "Patient ID") @PathVariable Long patientId) {
        
        log.info("Fetching queue entries for patient: {}", patientId);
        ApiResponse<List<AppointmentQueueDto>> response = appointmentQueueService.getQueueByPatient(patientId);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get queue by department", description = "Retrieves queue entries for a specific department")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Queue entries retrieved successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @GetMapping("/department/{departmentId}")
    @PreAuthorize("hasAuthority('APPOINTMENT_QUEUE_READ')")
    public ResponseEntity<ApiResponse<List<AppointmentQueueDto>>> getQueueByDepartment(
            @Parameter(description = "Department ID") @PathVariable Long departmentId) {
        
        log.info("Fetching queue entries for department: {}", departmentId);
        ApiResponse<List<AppointmentQueueDto>> response = appointmentQueueService.getQueueByDepartment(departmentId);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get queue by doctor", description = "Retrieves queue entries for a specific doctor")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Queue entries retrieved successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @GetMapping("/doctor/{doctorId}")
    @PreAuthorize("hasAuthority('APPOINTMENT_QUEUE_READ')")
    public ResponseEntity<ApiResponse<List<AppointmentQueueDto>>> getQueueByDoctor(
            @Parameter(description = "Doctor ID") @PathVariable Long doctorId) {
        
        log.info("Fetching queue entries for doctor: {}", doctorId);
        ApiResponse<List<AppointmentQueueDto>> response = appointmentQueueService.getQueueByDoctor(doctorId);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get waiting queue", description = "Retrieves all patients currently waiting")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Waiting queue retrieved successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @GetMapping("/waiting")
    @PreAuthorize("hasAuthority('APPOINTMENT_QUEUE_READ')")
    public ResponseEntity<ApiResponse<List<AppointmentQueueDto>>> getWaitingQueue() {
        
        log.info("Fetching waiting queue");
        ApiResponse<List<AppointmentQueueDto>> response = appointmentQueueService.getWaitingQueue();
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get queue by status", description = "Retrieves queue entries by status")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Queue entries retrieved successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @GetMapping("/status/{status}")
    @PreAuthorize("hasAuthority('APPOINTMENT_QUEUE_READ')")
    public ResponseEntity<ApiResponse<List<AppointmentQueueDto>>> getQueueByStatus(
            @Parameter(description = "Queue status") @PathVariable AppointmentQueue.QueueStatus status) {
        
        log.info("Fetching queue entries with status: {}", status);
        ApiResponse<List<AppointmentQueueDto>> response = appointmentQueueService.getQueueByStatus(status);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get queue by priority", description = "Retrieves queue entries by priority")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Queue entries retrieved successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @GetMapping("/priority/{priority}")
    @PreAuthorize("hasAuthority('APPOINTMENT_QUEUE_READ')")
    public ResponseEntity<ApiResponse<List<AppointmentQueueDto>>> getQueueByPriority(
            @Parameter(description = "Queue priority") @PathVariable AppointmentQueue.Priority priority) {
        
        log.info("Fetching queue entries with priority: {}", priority);
        ApiResponse<List<AppointmentQueueDto>> response = appointmentQueueService.getQueueByPriority(priority);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get queue with pagination", description = "Retrieves paginated queue entries")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Queue entries retrieved successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @GetMapping("/paginated")
    @PreAuthorize("hasAuthority('APPOINTMENT_QUEUE_READ')")
    public ResponseEntity<ApiResponse<Page<AppointmentQueueDto>>> getQueuePaginated(
            @Parameter(description = "Page number (0-based)") @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Page size") @RequestParam(defaultValue = "10") int size,
            @Parameter(description = "Sort field") @RequestParam(defaultValue = "createdOn") String sortBy,
            @Parameter(description = "Sort direction") @RequestParam(defaultValue = "desc") String sortDir) {
        
        log.info("Fetching paginated queue entries");
        
        Sort sort = sortDir.equalsIgnoreCase("desc") ? 
                Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page, size, sort);
        
        ApiResponse<Page<AppointmentQueueDto>> response = appointmentQueueService.getQueuePaginated(pageable);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Search queue", description = "Searches queue entries by patient name or queue number")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Queue entries searched successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @GetMapping("/search")
    @PreAuthorize("hasAuthority('APPOINTMENT_QUEUE_READ')")
    public ResponseEntity<ApiResponse<List<AppointmentQueueDto>>> searchQueue(
            @Parameter(description = "Search keyword") @RequestParam String keyword) {
        
        log.info("Searching queue entries with keyword: {}", keyword);
        ApiResponse<List<AppointmentQueueDto>> response = appointmentQueueService.searchQueue(keyword);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Start appointment", description = "Starts an appointment for a queue entry")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Appointment started successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid status transition"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Queue entry not found"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @PatchMapping("/{id}/start")
    @PreAuthorize("hasAuthority('APPOINTMENT_QUEUE_UPDATE')")
    public ResponseEntity<ApiResponse<AppointmentQueueDto>> startAppointment(
            @Parameter(description = "Queue entry ID") @PathVariable Long id,
            @RequestHeader(value = "X-User-Id", defaultValue = "system") String userId) {
        
        log.info("Starting appointment for queue entry: {}", id);
        ApiResponse<AppointmentQueueDto> response = appointmentQueueService.startAppointment(id, userId);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Complete appointment", description = "Completes an appointment for a queue entry")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Appointment completed successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid status transition"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Queue entry not found"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @PatchMapping("/{id}/complete")
    @PreAuthorize("hasAuthority('APPOINTMENT_QUEUE_UPDATE')")
    public ResponseEntity<ApiResponse<AppointmentQueueDto>> completeAppointment(
            @Parameter(description = "Queue entry ID") @PathVariable Long id,
            @RequestHeader(value = "X-User-Id", defaultValue = "system") String userId) {
        
        log.info("Completing appointment for queue entry: {}", id);
        ApiResponse<AppointmentQueueDto> response = appointmentQueueService.completeAppointment(id, userId);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Cancel appointment", description = "Cancels an appointment for a queue entry")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Appointment cancelled successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Cannot cancel completed appointment"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Queue entry not found"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @PatchMapping("/{id}/cancel")
    @PreAuthorize("hasAuthority('APPOINTMENT_QUEUE_UPDATE')")
    public ResponseEntity<ApiResponse<AppointmentQueueDto>> cancelAppointment(
            @Parameter(description = "Queue entry ID") @PathVariable Long id,
            @RequestHeader(value = "X-User-Id", defaultValue = "system") String userId) {
        
        log.info("Cancelling appointment for queue entry: {}", id);
        ApiResponse<AppointmentQueueDto> response = appointmentQueueService.cancelAppointment(id, userId);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get waiting count by department", description = "Returns count of waiting patients by department")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Waiting count retrieved successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @GetMapping("/waiting/count/department/{departmentId}")
    @PreAuthorize("hasAuthority('APPOINTMENT_QUEUE_READ')")
    public ResponseEntity<ApiResponse<Long>> getWaitingCountByDepartment(
            @Parameter(description = "Department ID") @PathVariable Long departmentId) {
        
        log.info("Counting waiting patients for department: {}", departmentId);
        ApiResponse<Long> response = appointmentQueueService.getWaitingCountByDepartment(departmentId);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get waiting count by doctor", description = "Returns count of waiting patients by doctor")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Waiting count retrieved successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @GetMapping("/waiting/count/doctor/{doctorId}")
    @PreAuthorize("hasAuthority('APPOINTMENT_QUEUE_READ')")
    public ResponseEntity<ApiResponse<Long>> getWaitingCountByDoctor(
            @Parameter(description = "Doctor ID") @PathVariable Long doctorId) {
        
        log.info("Counting waiting patients for doctor: {}", doctorId);
        ApiResponse<Long> response = appointmentQueueService.getWaitingCountByDoctor(doctorId);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get average waiting time", description = "Returns average waiting time for appointments")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Average waiting time retrieved successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @GetMapping("/analytics/average-waiting-time")
    @PreAuthorize("hasAuthority('APPOINTMENT_QUEUE_READ')")
    public ResponseEntity<ApiResponse<Double>> getAverageWaitingTime() {
        
        log.info("Calculating average waiting time");
        ApiResponse<Double> response = appointmentQueueService.getAverageWaitingTime();
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get average consultation duration", description = "Returns average consultation duration")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Average consultation duration retrieved successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @GetMapping("/analytics/average-consultation-duration")
    @PreAuthorize("hasAuthority('APPOINTMENT_QUEUE_READ')")
    public ResponseEntity<ApiResponse<Double>> getAverageConsultationDuration() {
        
        log.info("Calculating average consultation duration");
        ApiResponse<Double> response = appointmentQueueService.getAverageConsultationDuration();
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get overdue appointments", description = "Retrieves appointments that are overdue")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Overdue appointments retrieved successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @GetMapping("/overdue")
    @PreAuthorize("hasAuthority('APPOINTMENT_QUEUE_READ')")
    public ResponseEntity<ApiResponse<List<AppointmentQueueDto>>> getOverdueAppointments() {
        
        log.info("Fetching overdue appointments");
        ApiResponse<List<AppointmentQueueDto>> response = appointmentQueueService.getOverdueAppointments();
        return ResponseEntity.ok(response);
    }
}
