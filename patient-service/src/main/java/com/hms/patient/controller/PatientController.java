package com.hms.patient.controller;

import com.hms.common.dto.ApiResponse;
import com.hms.patient.dto.PatientDto;
import com.hms.patient.service.PatientService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/patients")
@RequiredArgsConstructor
@Tag(name = "Patient Management", description = "APIs for managing patients")
public class PatientController {

    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(PatientController.class);

    private final PatientService patientService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Create a new patient", description = "Creates a new patient in the system")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "201", description = "Patient created successfully",
            content = @Content(schema = @Schema(implementation = ApiResponse.class))),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid input data"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "409", description = "Patient already exists")
    })
    public ResponseEntity<ApiResponse<PatientDto>> createPatient(
            @Valid @RequestBody PatientDto patientDto,
            @RequestHeader("X-User-Id") String userId) {
        
        log.info("Creating new patient by user: {}", userId);
        PatientDto createdPatient = patientService.createPatient(patientDto, userId);
        
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.created(createdPatient, "Patient created successfully", "/api/patients"));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get patient by ID", description = "Retrieves patient details by their ID")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Patient found",
            content = @Content(schema = @Schema(implementation = ApiResponse.class))),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Patient not found")
    })
    public ResponseEntity<ApiResponse<PatientDto>> getPatientById(
            @Parameter(description = "Patient ID", required = true)
            @PathVariable Long id) {
        
        log.info("Fetching patient with ID: {}", id);
        PatientDto patient = patientService.getPatientById(id);
        
        return ResponseEntity.ok(ApiResponse.success(patient, "Patient retrieved successfully", "/api/patients/" + id));
    }

    @GetMapping("/uhid/{uhid}")
    @Operation(summary = "Get patient by UHID", description = "Retrieves patient details by their UHID")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Patient found",
            content = @Content(schema = @Schema(implementation = ApiResponse.class))),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Patient not found")
    })
    public ResponseEntity<ApiResponse<PatientDto>> getPatientByUhid(
            @Parameter(description = "Patient UHID", required = true)
            @PathVariable String uhid) {
        
        log.info("Fetching patient with UHID: {}", uhid);
        PatientDto patient = patientService.getPatientByUhid(uhid);
        
        return ResponseEntity.ok(ApiResponse.success(patient, "Patient retrieved successfully", "/api/patients/uhid/" + uhid));
    }

    @GetMapping("/search")
    @Operation(summary = "Search patients", description = "Search patients by various criteria with pagination")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Search completed successfully",
            content = @Content(schema = @Schema(implementation = ApiResponse.class)))
    })
    public ResponseEntity<ApiResponse<Page<PatientDto>>> searchPatients(
            @Parameter(description = "First name to search")
            @RequestParam(required = false) String firstName,
            
            @Parameter(description = "Last name to search")
            @RequestParam(required = false) String lastName,
            
            @Parameter(description = "Phone number to search")
            @RequestParam(required = false) String phone,
            
            @Parameter(description = "Email to search")
            @RequestParam(required = false) String email,
            
            @Parameter(description = "Page number (0-based)", example = "0")
            @RequestParam(defaultValue = "0") int page,
            
            @Parameter(description = "Page size", example = "10")
            @RequestParam(defaultValue = "10") int size,
            
            @Parameter(description = "Sort field", example = "firstName")
            @RequestParam(defaultValue = "firstName") String sortBy,
            
            @Parameter(description = "Sort direction (asc/desc)", example = "asc")
            @RequestParam(defaultValue = "asc") String sortDir) {
        
        log.info("Searching patients with criteria");
        Page<PatientDto> patients = patientService.searchPatients(firstName, lastName, phone, email, page, size, sortBy, sortDir);
        
        return ResponseEntity.ok(ApiResponse.success(patients, "Search completed successfully", "/api/patients/search"));
    }

    @GetMapping("/quick-search")
    @Operation(summary = "Quick search patients", description = "Quick search patients by name, UHID, or phone")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Quick search completed successfully",
            content = @Content(schema = @Schema(implementation = ApiResponse.class)))
    })
    public ResponseEntity<ApiResponse<List<PatientDto>>> quickSearch(
            @Parameter(description = "Search term", required = true)
            @RequestParam String searchTerm) {
        
        log.info("Quick searching patients with term: {}", searchTerm);
        List<PatientDto> patients = patientService.quickSearch(searchTerm);
        
        return ResponseEntity.ok(ApiResponse.success(patients, "Quick search completed successfully", "/api/patients/quick-search"));
    }

    @GetMapping("/date-of-birth")
    @Operation(summary = "Get patients by date of birth range", description = "Retrieves patients born within a date range")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Patients retrieved successfully",
            content = @Content(schema = @Schema(implementation = ApiResponse.class)))
    })
    public ResponseEntity<ApiResponse<List<PatientDto>>> getPatientsByDateOfBirthRange(
            @Parameter(description = "Start date", required = true)
            @RequestParam LocalDate startDate,
            
            @Parameter(description = "End date", required = true)
            @RequestParam LocalDate endDate,
            
            @Parameter(description = "Gender filter")
            @RequestParam(required = false) com.hms.common.enums.GenderEnum gender) {
        
        log.info("Fetching patients by date of birth range");
        List<PatientDto> patients = patientService.getPatientsByDateOfBirthRange(startDate, endDate, gender);
        
        return ResponseEntity.ok(ApiResponse.success(patients, "Patients retrieved successfully", "/api/patients/date-of-birth"));
    }

    @GetMapping("/blood-group/{bloodGroup}")
    @Operation(summary = "Get patients by blood group", description = "Retrieves patients with specific blood group")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Patients retrieved successfully",
            content = @Content(schema = @Schema(implementation = ApiResponse.class)))
    })
    public ResponseEntity<ApiResponse<List<PatientDto>>> getPatientsByBloodGroup(
            @Parameter(description = "Blood group", required = true)
            @PathVariable com.hms.common.enums.BloodGroupEnum bloodGroup) {
        
        log.info("Fetching patients with blood group: {}", bloodGroup);
        List<PatientDto> patients = patientService.getPatientsByBloodGroup(bloodGroup);
        
        return ResponseEntity.ok(ApiResponse.success(patients, "Patients retrieved successfully", "/api/patients/blood-group/" + bloodGroup));
    }

    @GetMapping("/count/active")
    @Operation(summary = "Get active patients count", description = "Returns the count of active patients")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Count retrieved successfully",
            content = @Content(schema = @Schema(implementation = ApiResponse.class)))
    })
    public ResponseEntity<ApiResponse<Long>> getActivePatientsCount() {
        log.info("Counting active patients");
        long count = patientService.getActivePatientsCount();
        
        return ResponseEntity.ok(ApiResponse.success(count, "Active patients count retrieved successfully", "/api/patients/count/active"));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update patient", description = "Updates patient details")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Patient updated successfully",
            content = @Content(schema = @Schema(implementation = ApiResponse.class))),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid input data"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Patient not found"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "409", description = "Patient data conflict")
    })
    public ResponseEntity<ApiResponse<PatientDto>> updatePatient(
            @Parameter(description = "Patient ID", required = true)
            @PathVariable Long id,
            
            @Valid @RequestBody PatientDto patientDto,
            @RequestHeader("X-User-Id") String userId) {
        
        log.info("Updating patient with ID: {} by user: {}", id, userId);
        PatientDto updatedPatient = patientService.updatePatient(id, patientDto, userId);
        
        return ResponseEntity.ok(ApiResponse.success(updatedPatient, "Patient updated successfully", "/api/patients/" + id));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete patient", description = "Deactivates a patient (soft delete)")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Patient deactivated successfully",
            content = @Content(schema = @Schema(implementation = ApiResponse.class))),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Patient not found")
    })
    public ResponseEntity<ApiResponse<Void>> deletePatient(
            @Parameter(description = "Patient ID", required = true)
            @PathVariable Long id) {
        
        log.info("Deactivating patient with ID: {}", id);
        patientService.deletePatient(id);
        
        return ResponseEntity.ok(ApiResponse.success(null, "Patient deactivated successfully", "/api/patients/" + id));
    }
}
