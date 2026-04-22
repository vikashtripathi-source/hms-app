package com.hms.reception.controller;

import com.hms.common.dto.ApiResponse;
import com.hms.reception.dto.WalkInPatientCreateDto;
import com.hms.reception.dto.WalkInPatientDto;
import com.hms.reception.entity.WalkInPatient;
import com.hms.reception.service.WalkInPatientService;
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
@RequestMapping("/api/v1/walk-in-patients")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Walk-in Patient Management", description = "APIs for managing walk-in patients")
@SecurityRequirement(name = "Bearer Authentication")
public class WalkInPatientController {

    private final WalkInPatientService walkInPatientService;

    @Operation(summary = "Register walk-in patient", description = "Registers a new walk-in patient")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "201", description = "Walk-in patient registered successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid input"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @PostMapping
    @PreAuthorize("hasAuthority('WALK_IN_PATIENT_CREATE')")
    public ResponseEntity<ApiResponse<WalkInPatientDto>> registerWalkInPatient(
            @Valid @RequestBody WalkInPatientCreateDto walkInCreateDto,
            @RequestHeader(value = "X-User-Id", defaultValue = "system") String userId) {
        
        log.info("Registering walk-in patient: {} {}", walkInCreateDto.getFirstName(), walkInCreateDto.getLastName());
        ApiResponse<WalkInPatientDto> response = walkInPatientService.registerWalkInPatient(walkInCreateDto, userId);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @Operation(summary = "Get walk-in patient by ID", description = "Retrieves walk-in patient details by its ID")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Walk-in patient found"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Walk-in patient not found"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('WALK_IN_PATIENT_READ')")
    public ResponseEntity<ApiResponse<WalkInPatientDto>> getWalkInPatientById(
            @Parameter(description = "Walk-in patient ID") @PathVariable Long id) {
        
        log.info("Fetching walk-in patient with ID: {}", id);
        ApiResponse<WalkInPatientDto> response = walkInPatientService.getWalkInPatientById(id);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get walk-in patient by number", description = "Retrieves walk-in patient details by its walk-in number")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Walk-in patient found"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Walk-in patient not found"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @GetMapping("/number/{walkInNumber}")
    @PreAuthorize("hasAuthority('WALK_IN_PATIENT_READ')")
    public ResponseEntity<ApiResponse<WalkInPatientDto>> getWalkInPatientByNumber(
            @Parameter(description = "Walk-in number") @PathVariable String walkInNumber) {
        
        log.info("Fetching walk-in patient with number: {}", walkInNumber);
        ApiResponse<WalkInPatientDto> response = walkInPatientService.getWalkInPatientByNumber(walkInNumber);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get walk-in records by patient", description = "Retrieves walk-in records for a specific patient")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Walk-in records retrieved successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @GetMapping("/patient/{patientId}")
    @PreAuthorize("hasAuthority('WALK_IN_PATIENT_READ')")
    public ResponseEntity<ApiResponse<List<WalkInPatientDto>>> getWalkInPatientsByPatientId(
            @Parameter(description = "Patient ID") @PathVariable Long patientId) {
        
        log.info("Fetching walk-in records for patient: {}", patientId);
        ApiResponse<List<WalkInPatientDto>> response = walkInPatientService.getWalkInPatientsByPatientId(patientId);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get waiting walk-in patients", description = "Retrieves all walk-in patients currently waiting")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Waiting walk-in patients retrieved successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @GetMapping("/waiting")
    @PreAuthorize("hasAuthority('WALK_IN_PATIENT_READ')")
    public ResponseEntity<ApiResponse<List<WalkInPatientDto>>> getWaitingWalkInPatients() {
        
        log.info("Fetching waiting walk-in patients");
        ApiResponse<List<WalkInPatientDto>> response = walkInPatientService.getWaitingWalkInPatients();
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get walk-in patients by status", description = "Retrieves walk-in patients by status")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Walk-in patients retrieved successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @GetMapping("/status/{status}")
    @PreAuthorize("hasAuthority('WALK_IN_PATIENT_READ')")
    public ResponseEntity<ApiResponse<List<WalkInPatientDto>>> getWalkInPatientsByStatus(
            @Parameter(description = "Walk-in status") @PathVariable WalkInPatient.WalkInStatus status) {
        
        log.info("Fetching walk-in patients with status: {}", status);
        ApiResponse<List<WalkInPatientDto>> response = walkInPatientService.getWalkInPatientsByStatus(status);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get walk-in patients by severity", description = "Retrieves walk-in patients by severity level")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Walk-in patients retrieved successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @GetMapping("/severity/{severity}")
    @PreAuthorize("hasAuthority('WALK_IN_PATIENT_READ')")
    public ResponseEntity<ApiResponse<List<WalkInPatientDto>>> getWalkInPatientsBySeverity(
            @Parameter(description = "Severity level") @PathVariable WalkInPatient.Severity severity) {
        
        log.info("Fetching walk-in patients with severity: {}", severity);
        ApiResponse<List<WalkInPatientDto>> response = walkInPatientService.getWalkInPatientsBySeverity(severity);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get walk-in patients by department", description = "Retrieves walk-in patients for a specific department")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Walk-in patients retrieved successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @GetMapping("/department/{departmentId}")
    @PreAuthorize("hasAuthority('WALK_IN_PATIENT_READ')")
    public ResponseEntity<ApiResponse<List<WalkInPatientDto>>> getWalkInPatientsByDepartment(
            @Parameter(description = "Department ID") @PathVariable Long departmentId) {
        
        log.info("Fetching walk-in patients for department: {}", departmentId);
        ApiResponse<List<WalkInPatientDto>> response = walkInPatientService.getWalkInPatientsByDepartment(departmentId);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get walk-in patients by doctor", description = "Retrieves walk-in patients for a specific doctor")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Walk-in patients retrieved successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @GetMapping("/doctor/{doctorId}")
    @PreAuthorize("hasAuthority('WALK_IN_PATIENT_READ')")
    public ResponseEntity<ApiResponse<List<WalkInPatientDto>>> getWalkInPatientsByDoctor(
            @Parameter(description = "Doctor ID") @PathVariable Long doctorId) {
        
        log.info("Fetching walk-in patients for doctor: {}", doctorId);
        ApiResponse<List<WalkInPatientDto>> response = walkInPatientService.getWalkInPatientsByDoctor(doctorId);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get walk-in patients with pagination", description = "Retrieves paginated walk-in patients")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Walk-in patients retrieved successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @GetMapping("/paginated")
    @PreAuthorize("hasAuthority('WALK_IN_PATIENT_READ')")
    public ResponseEntity<ApiResponse<Page<WalkInPatientDto>>> getWalkInPatientsPaginated(
            @Parameter(description = "Page number (0-based)") @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Page size") @RequestParam(defaultValue = "10") int size,
            @Parameter(description = "Sort field") @RequestParam(defaultValue = "arrivalTime") String sortBy,
            @Parameter(description = "Sort direction") @RequestParam(defaultValue = "desc") String sortDir) {
        
        log.info("Fetching paginated walk-in patients");
        
        Sort sort = sortDir.equalsIgnoreCase("desc") ? 
                Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page, size, sort);
        
        ApiResponse<Page<WalkInPatientDto>> response = walkInPatientService.getWalkInPatientsPaginated(pageable);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Search walk-in patients", description = "Searches walk-in patients by name or walk-in number")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Walk-in patients searched successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @GetMapping("/search")
    @PreAuthorize("hasAuthority('WALK_IN_PATIENT_READ')")
    public ResponseEntity<ApiResponse<List<WalkInPatientDto>>> searchWalkInPatients(
            @Parameter(description = "Search keyword") @RequestParam String keyword) {
        
        log.info("Searching walk-in patients with keyword: {}", keyword);
        ApiResponse<List<WalkInPatientDto>> response = walkInPatientService.searchWalkInPatients(keyword);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Update triage notes", description = "Updates triage notes for a walk-in patient")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Triage notes updated successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid status transition"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Walk-in patient not found"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @PatchMapping("/{id}/triage")
    @PreAuthorize("hasAuthority('WALK_IN_PATIENT_UPDATE')")
    public ResponseEntity<ApiResponse<WalkInPatientDto>> updateTriageNotes(
            @Parameter(description = "Walk-in patient ID") @PathVariable Long id,
            @Parameter(description = "Triage notes") @RequestParam String triageNotes,
            @Parameter(description = "Triage nurse ID") @RequestParam Long triageNurseId,
            @Parameter(description = "Triage nurse name") @RequestParam String triageNurseName,
            @RequestHeader(value = "X-User-Id", defaultValue = "system") String userId) {
        
        log.info("Updating triage notes for walk-in patient: {}", id);
        ApiResponse<WalkInPatientDto> response = walkInPatientService.updateTriageNotes(id, triageNotes, triageNurseId, triageNurseName, userId);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Assign to doctor", description = "Assigns a walk-in patient to a doctor")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Patient assigned to doctor successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid status transition"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Walk-in patient not found"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @PatchMapping("/{id}/assign")
    @PreAuthorize("hasAuthority('WALK_IN_PATIENT_UPDATE')")
    public ResponseEntity<ApiResponse<WalkInPatientDto>> assignToDoctor(
            @Parameter(description = "Walk-in patient ID") @PathVariable Long id,
            @Parameter(description = "Doctor ID") @RequestParam Long doctorId,
            @Parameter(description = "Doctor name") @RequestParam String doctorName,
            @RequestHeader(value = "X-User-Id", defaultValue = "system") String userId) {
        
        log.info("Assigning walk-in patient to doctor: {}", id);
        ApiResponse<WalkInPatientDto> response = walkInPatientService.assignToDoctor(id, doctorId, doctorName, userId);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Start consultation", description = "Starts consultation for a walk-in patient")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Consultation started successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid status transition"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Walk-in patient not found"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @PatchMapping("/{id}/start-consultation")
    @PreAuthorize("hasAuthority('WALK_IN_PATIENT_UPDATE')")
    public ResponseEntity<ApiResponse<WalkInPatientDto>> startConsultation(
            @Parameter(description = "Walk-in patient ID") @PathVariable Long id,
            @RequestHeader(value = "X-User-Id", defaultValue = "system") String userId) {
        
        log.info("Starting consultation for walk-in patient: {}", id);
        ApiResponse<WalkInPatientDto> response = walkInPatientService.startConsultation(id, userId);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Complete consultation", description = "Completes consultation for a walk-in patient")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Consultation completed successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid status transition"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Walk-in patient not found"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @PatchMapping("/{id}/complete-consultation")
    @PreAuthorize("hasAuthority('WALK_IN_PATIENT_UPDATE')")
    public ResponseEntity<ApiResponse<WalkInPatientDto>> completeConsultation(
            @Parameter(description = "Walk-in patient ID") @PathVariable Long id,
            @RequestHeader(value = "X-User-Id", defaultValue = "system") String userId) {
        
        log.info("Completing consultation for walk-in patient: {}", id);
        ApiResponse<WalkInPatientDto> response = walkInPatientService.completeConsultation(id, userId);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Cancel walk-in", description = "Cancels a walk-in patient registration")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Walk-in patient cancelled successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Cannot cancel completed consultation"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Walk-in patient not found"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @PatchMapping("/{id}/cancel")
    @PreAuthorize("hasAuthority('WALK_IN_PATIENT_UPDATE')")
    public ResponseEntity<ApiResponse<WalkInPatientDto>> cancelWalkIn(
            @Parameter(description = "Walk-in patient ID") @PathVariable Long id,
            @RequestHeader(value = "X-User-Id", defaultValue = "system") String userId) {
        
        log.info("Cancelling walk-in patient: {}", id);
        ApiResponse<WalkInPatientDto> response = walkInPatientService.cancelWalkIn(id, userId);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get waiting count", description = "Returns count of waiting walk-in patients")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Waiting count retrieved successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @GetMapping("/waiting/count")
    @PreAuthorize("hasAuthority('WALK_IN_PATIENT_READ')")
    public ResponseEntity<ApiResponse<Long>> getWaitingCount() {
        
        log.info("Counting waiting walk-in patients");
        ApiResponse<Long> response = walkInPatientService.getWaitingCount();
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get waiting count by department", description = "Returns count of waiting walk-in patients by department")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Waiting count retrieved successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @GetMapping("/waiting/count/department/{departmentId}")
    @PreAuthorize("hasAuthority('WALK_IN_PATIENT_READ')")
    public ResponseEntity<ApiResponse<Long>> getWaitingCountByDepartment(
            @Parameter(description = "Department ID") @PathVariable Long departmentId) {
        
        log.info("Counting waiting walk-in patients for department: {}", departmentId);
        ApiResponse<Long> response = walkInPatientService.getWaitingCountByDepartment(departmentId);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get waiting count by doctor", description = "Returns count of waiting walk-in patients by doctor")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Waiting count retrieved successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @GetMapping("/waiting/count/doctor/{doctorId}")
    @PreAuthorize("hasAuthority('WALK_IN_PATIENT_READ')")
    public ResponseEntity<ApiResponse<Long>> getWaitingCountByDoctor(
            @Parameter(description = "Doctor ID") @PathVariable Long doctorId) {
        
        log.info("Counting waiting walk-in patients for doctor: {}", doctorId);
        ApiResponse<Long> response = walkInPatientService.getWaitingCountByDoctor(doctorId);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get average wait time", description = "Returns average wait time for walk-in patients")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Average wait time retrieved successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @GetMapping("/analytics/average-wait-time")
    @PreAuthorize("hasAuthority('WALK_IN_PATIENT_READ')")
    public ResponseEntity<ApiResponse<Double>> getAverageWaitTime() {
        
        log.info("Calculating average wait time for walk-in patients");
        ApiResponse<Double> response = walkInPatientService.getAverageWaitTime();
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get long waiting patients", description = "Retrieves patients waiting longer than threshold")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Long waiting patients retrieved successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @GetMapping("/long-waiting")
    @PreAuthorize("hasAuthority('WALK_IN_PATIENT_READ')")
    public ResponseEntity<ApiResponse<List<WalkInPatientDto>>> getLongWaitingPatients(
            @Parameter(description = "Threshold in minutes") @RequestParam(defaultValue = "60") int thresholdMinutes) {
        
        log.info("Fetching long waiting patients (threshold: {} minutes)", thresholdMinutes);
        ApiResponse<List<WalkInPatientDto>> response = walkInPatientService.getLongWaitingPatients(thresholdMinutes);
        return ResponseEntity.ok(response);
    }
}
