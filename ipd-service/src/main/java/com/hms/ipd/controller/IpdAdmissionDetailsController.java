package com.hms.ipd.controller;

import com.hms.common.dto.ApiResponse;
import com.hms.ipd.dto.IpdAdmissionDetailsDto;
import com.hms.ipd.service.IpdAdmissionDetailsService;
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

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/ipd/admissions")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "IPD Admission Management", description = "APIs for managing IPD admissions")
public class IpdAdmissionDetailsController {

    private final IpdAdmissionDetailsService admissionDetailsService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Create a new IPD admission", description = "Creates a new IPD admission in the system")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "201", description = "IPD admission created successfully",
            content = @Content(schema = @Schema(implementation = ApiResponse.class))),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid input data"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "409", description = "IPD admission already exists")
    })
    public ResponseEntity<ApiResponse<IpdAdmissionDetailsDto>> createAdmission(
            @Valid @RequestBody IpdAdmissionDetailsDto admissionDetailsDto,
            @RequestHeader("X-User-Id") String userId) {
        
        log.info("Creating new IPD admission by user: {}", userId);
        IpdAdmissionDetailsDto createdAdmission = admissionDetailsService.createAdmission(admissionDetailsDto, userId);
        
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.created(createdAdmission, "IPD admission created successfully", "/api/ipd/admissions"));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get IPD admission by ID", description = "Retrieves IPD admission details by their ID")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "IPD admission found",
            content = @Content(schema = @Schema(implementation = ApiResponse.class))),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "IPD admission not found")
    })
    public ResponseEntity<ApiResponse<IpdAdmissionDetailsDto>> getAdmissionById(
            @Parameter(description = "IPD admission ID", required = true)
            @PathVariable Long id) {
        
        log.info("Fetching IPD admission with ID: {}", id);
        IpdAdmissionDetailsDto admission = admissionDetailsService.getAdmissionById(id);
        
        return ResponseEntity.ok(ApiResponse.success(admission, "IPD admission retrieved successfully", "/api/ipd/admissions/" + id));
    }

    @GetMapping("/admission-no/{admissionNo}")
    @Operation(summary = "Get IPD admission by admission number", description = "Retrieves IPD admission details by admission number")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "IPD admission found",
            content = @Content(schema = @Schema(implementation = ApiResponse.class))),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "IPD admission not found")
    })
    public ResponseEntity<ApiResponse<IpdAdmissionDetailsDto>> getAdmissionByAdmissionNo(
            @Parameter(description = "Admission number", required = true)
            @PathVariable String admissionNo) {
        
        log.info("Fetching IPD admission with admission number: {}", admissionNo);
        IpdAdmissionDetailsDto admission = admissionDetailsService.getAdmissionByAdmissionNo(admissionNo);
        
        return ResponseEntity.ok(ApiResponse.success(admission, "IPD admission retrieved successfully", "/api/ipd/admissions/admission-no/" + admissionNo));
    }

    @GetMapping("/search")
    @Operation(summary = "Search IPD admissions", description = "Search IPD admissions by various criteria with pagination")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Search completed successfully",
            content = @Content(schema = @Schema(implementation = ApiResponse.class)))
    })
    public ResponseEntity<ApiResponse<Page<IpdAdmissionDetailsDto>>> searchAdmissions(
            @Parameter(description = "Admission number to search")
            @RequestParam(required = false) String admissionNo,
            
            @Parameter(description = "Patient ID filter")
            @RequestParam(required = false) Integer patientId,
            
            @Parameter(description = "Admitting doctor ID filter")
            @RequestParam(required = false) Integer admittingDoctorId,
            
            @Parameter(description = "Department ID filter")
            @RequestParam(required = false) Integer departmentId,
            
            @Parameter(description = "Bed ID filter")
            @RequestParam(required = false) Integer bedId,
            
            @Parameter(description = "Ward ID filter")
            @RequestParam(required = false) Integer wardId,
            
            @Parameter(description = "IPD status filter")
            @RequestParam(required = false) String ipdStatus,
            
            @Parameter(description = "Admission date from filter")
            @RequestParam(required = false) LocalDateTime admissionDateFrom,
            
            @Parameter(description = "Admission date to filter")
            @RequestParam(required = false) LocalDateTime admissionDateTo,
            
            @Parameter(description = "Discharge date from filter")
            @RequestParam(required = false) LocalDateTime dischargeDateFrom,
            
            @Parameter(description = "Discharge date to filter")
            @RequestParam(required = false) LocalDateTime dischargeDateTo,
            
            @Parameter(description = "Page number (0-based)", example = "0")
            @RequestParam(defaultValue = "0") int page,
            
            @Parameter(description = "Page size", example = "10")
            @RequestParam(defaultValue = "10") int size,
            
            @Parameter(description = "Sort field", example = "admissionDate")
            @RequestParam(defaultValue = "admissionDate") String sortBy,
            
            @Parameter(description = "Sort direction (asc/desc)", example = "desc")
            @RequestParam(defaultValue = "desc") String sortDir) {
        
        log.info("Searching IPD admissions with criteria");
        Page<IpdAdmissionDetailsDto> admissions = admissionDetailsService.searchAdmissions(
                admissionNo, patientId, admittingDoctorId, departmentId, bedId, wardId, ipdStatus, 
                admissionDateFrom, admissionDateTo, dischargeDateFrom, dischargeDateTo, page, size, sortBy, sortDir);
        
        return ResponseEntity.ok(ApiResponse.success(admissions, "Search completed successfully", "/api/ipd/admissions/search"));
    }

    @GetMapping("/quick-search")
    @Operation(summary = "Quick search IPD admissions", description = "Quick search IPD admissions by admission number or patient name")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Quick search completed successfully",
            content = @Content(schema = @Schema(implementation = ApiResponse.class)))
    })
    public ResponseEntity<ApiResponse<List<IpdAdmissionDetailsDto>>> quickSearch(
            @Parameter(description = "Search term", required = true)
            @RequestParam String searchTerm) {
        
        log.info("Quick searching IPD admissions with term: {}", searchTerm);
        List<IpdAdmissionDetailsDto> admissions = admissionDetailsService.quickSearch(searchTerm);
        
        return ResponseEntity.ok(ApiResponse.success(admissions, "Quick search completed successfully", "/api/ipd/admissions/quick-search"));
    }

    @GetMapping("/patient/{patientId}")
    @Operation(summary = "Get IPD admissions by patient", description = "Retrieves IPD admissions for a specific patient")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "IPD admissions retrieved successfully",
            content = @Content(schema = @Schema(implementation = ApiResponse.class)))
    })
    public ResponseEntity<ApiResponse<List<IpdAdmissionDetailsDto>>> getAdmissionsByPatient(
            @Parameter(description = "Patient ID", required = true)
            @PathVariable Integer patientId) {
        
        log.info("Fetching IPD admissions for patient ID: {}", patientId);
        List<IpdAdmissionDetailsDto> admissions = admissionDetailsService.getAdmissionsByPatientId(patientId);
        
        return ResponseEntity.ok(ApiResponse.success(admissions, "IPD admissions retrieved successfully", "/api/ipd/admissions/patient/" + patientId));
    }

    @GetMapping("/doctor/{doctorId}")
    @Operation(summary = "Get IPD admissions by doctor", description = "Retrieves IPD admissions for a specific doctor")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "IPD admissions retrieved successfully",
            content = @Content(schema = @Schema(implementation = ApiResponse.class)))
    })
    public ResponseEntity<ApiResponse<List<IpdAdmissionDetailsDto>>> getAdmissionsByDoctor(
            @Parameter(description = "Doctor ID", required = true)
            @PathVariable Integer doctorId) {
        
        log.info("Fetching IPD admissions for doctor ID: {}", doctorId);
        List<IpdAdmissionDetailsDto> admissions = admissionDetailsService.getAdmissionsByDoctorId(doctorId);
        
        return ResponseEntity.ok(ApiResponse.success(admissions, "IPD admissions retrieved successfully", "/api/ipd/admissions/doctor/" + doctorId));
    }

    @GetMapping("/department/{departmentId}")
    @Operation(summary = "Get IPD admissions by department", description = "Retrieves IPD admissions for a specific department")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "IPD admissions retrieved successfully",
            content = @Content(schema = @Schema(implementation = ApiResponse.class)))
    })
    public ResponseEntity<ApiResponse<List<IpdAdmissionDetailsDto>>> getAdmissionsByDepartment(
            @Parameter(description = "Department ID", required = true)
            @PathVariable Integer departmentId) {
        
        log.info("Fetching IPD admissions for department ID: {}", departmentId);
        List<IpdAdmissionDetailsDto> admissions = admissionDetailsService.getAdmissionsByDepartmentId(departmentId);
        
        return ResponseEntity.ok(ApiResponse.success(admissions, "IPD admissions retrieved successfully", "/api/ipd/admissions/department/" + departmentId));
    }

    @GetMapping("/bed/{bedId}")
    @Operation(summary = "Get IPD admissions by bed", description = "Retrieves IPD admissions for a specific bed")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "IPD admissions retrieved successfully",
            content = @Content(schema = @Schema(implementation = ApiResponse.class)))
    })
    public ResponseEntity<ApiResponse<List<IpdAdmissionDetailsDto>>> getAdmissionsByBed(
            @Parameter(description = "Bed ID", required = true)
            @PathVariable Integer bedId) {
        
        log.info("Fetching IPD admissions for bed ID: {}", bedId);
        List<IpdAdmissionDetailsDto> admissions = admissionDetailsService.getAdmissionsByBedId(bedId);
        
        return ResponseEntity.ok(ApiResponse.success(admissions, "IPD admissions retrieved successfully", "/api/ipd/admissions/bed/" + bedId));
    }

    @GetMapping("/ward/{wardId}")
    @Operation(summary = "Get IPD admissions by ward", description = "Retrieves IPD admissions for a specific ward")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "IPD admissions retrieved successfully",
            content = @Content(schema = @Schema(implementation = ApiResponse.class)))
    })
    public ResponseEntity<ApiResponse<List<IpdAdmissionDetailsDto>>> getAdmissionsByWard(
            @Parameter(description = "Ward ID", required = true)
            @PathVariable Integer wardId) {
        
        log.info("Fetching IPD admissions for ward ID: {}", wardId);
        List<IpdAdmissionDetailsDto> admissions = admissionDetailsService.getAdmissionsByWardId(wardId);
        
        return ResponseEntity.ok(ApiResponse.success(admissions, "IPD admissions retrieved successfully", "/api/ipd/admissions/ward/" + wardId));
    }

    @GetMapping("/status/{status}")
    @Operation(summary = "Get IPD admissions by status", description = "Retrieves IPD admissions by status")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "IPD admissions retrieved successfully",
            content = @Content(schema = @Schema(implementation = ApiResponse.class)))
    })
    public ResponseEntity<ApiResponse<List<IpdAdmissionDetailsDto>>> getAdmissionsByStatus(
            @Parameter(description = "IPD status", required = true)
            @PathVariable String status) {
        
        log.info("Fetching IPD admissions by status: {}", status);
        List<IpdAdmissionDetailsDto> admissions = admissionDetailsService.getAdmissionsByStatus(status);
        
        return ResponseEntity.ok(ApiResponse.success(admissions, "IPD admissions retrieved successfully", "/api/ipd/admissions/status/" + status));
    }

    @GetMapping("/admission-date-range")
    @Operation(summary = "Get IPD admissions by admission date range", description = "Retrieves IPD admissions within an admission date range")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "IPD admissions retrieved successfully",
            content = @Content(schema = @Schema(implementation = ApiResponse.class)))
    })
    public ResponseEntity<ApiResponse<List<IpdAdmissionDetailsDto>>> getAdmissionsByAdmissionDateRange(
            @Parameter(description = "Start date", required = true)
            @RequestParam LocalDateTime startDate,
            
            @Parameter(description = "End date", required = true)
            @RequestParam LocalDateTime endDate) {
        
        log.info("Fetching IPD admissions for admission date range: {} to {}", startDate, endDate);
        List<IpdAdmissionDetailsDto> admissions = admissionDetailsService.getAdmissionsByAdmissionDateRange(startDate, endDate);
        
        return ResponseEntity.ok(ApiResponse.success(admissions, "IPD admissions retrieved successfully", "/api/ipd/admissions/admission-date-range"));
    }

    @GetMapping("/discharge-date-range")
    @Operation(summary = "Get IPD admissions by discharge date range", description = "Retrieves IPD admissions within a discharge date range")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "IPD admissions retrieved successfully",
            content = @Content(schema = @Schema(implementation = ApiResponse.class)))
    })
    public ResponseEntity<ApiResponse<List<IpdAdmissionDetailsDto>>> getAdmissionsByDischargeDateRange(
            @Parameter(description = "Start date", required = true)
            @RequestParam LocalDateTime startDate,
            
            @Parameter(description = "End date", required = true)
            @RequestParam LocalDateTime endDate) {
        
        log.info("Fetching IPD admissions for discharge date range: {} to {}", startDate, endDate);
        List<IpdAdmissionDetailsDto> admissions = admissionDetailsService.getAdmissionsByDischargeDateRange(startDate, endDate);
        
        return ResponseEntity.ok(ApiResponse.success(admissions, "IPD admissions retrieved successfully", "/api/ipd/admissions/discharge-date-range"));
    }

    @GetMapping("/count/date-range")
    @Operation(summary = "Get IPD admissions count by date range", description = "Returns count of IPD admissions for a date range")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Count retrieved successfully",
            content = @Content(schema = @Schema(implementation = ApiResponse.class)))
    })
    public ResponseEntity<ApiResponse<Long>> getAdmissionsCountByDateRange(
            @Parameter(description = "Start date", required = true)
            @RequestParam LocalDateTime startDate,
            
            @Parameter(description = "End date", required = true)
            @RequestParam LocalDateTime endDate) {
        
        log.info("Counting IPD admissions for date range: {} to {}", startDate, endDate);
        long count = admissionDetailsService.getAdmissionsCountByDateRange(startDate, endDate);
        
        return ResponseEntity.ok(ApiResponse.success(count, "IPD admissions count retrieved successfully", "/api/ipd/admissions/count/date-range"));
    }

    @GetMapping("/count/status/{status}")
    @Operation(summary = "Get IPD admissions count by status", description = "Returns count of IPD admissions by status")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Count retrieved successfully",
            content = @Content(schema = @Schema(implementation = ApiResponse.class)))
    })
    public ResponseEntity<ApiResponse<Long>> getAdmissionsCountByStatus(
            @Parameter(description = "IPD status", required = true)
            @PathVariable String status) {
        
        log.info("Counting IPD admissions by status: {}", status);
        long count = admissionDetailsService.getAdmissionsCountByStatus(status);
        
        return ResponseEntity.ok(ApiResponse.success(count, "IPD admissions count retrieved successfully", "/api/ipd/admissions/count/status/" + status));
    }

    @GetMapping("/occupancy/bed/{bedId}")
    @Operation(summary = "Get bed occupancy", description = "Returns current occupancy count for a specific bed")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Occupancy retrieved successfully",
            content = @Content(schema = @Schema(implementation = ApiResponse.class)))
    })
    public ResponseEntity<ApiResponse<Long>> getBedOccupancy(
            @Parameter(description = "Bed ID", required = true)
            @PathVariable Integer bedId) {
        
        log.info("Getting current occupancy for bed ID: {}", bedId);
        long occupancy = admissionDetailsService.getCurrentOccupancyByBed(bedId);
        
        return ResponseEntity.ok(ApiResponse.success(occupancy, "Bed occupancy retrieved successfully", "/api/ipd/admissions/occupancy/bed/" + bedId));
    }

    @GetMapping("/occupancy/ward/{wardId}")
    @Operation(summary = "Get ward occupancy", description = "Returns current occupancy count for a specific ward")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Occupancy retrieved successfully",
            content = @Content(schema = @Schema(implementation = ApiResponse.class)))
    })
    public ResponseEntity<ApiResponse<Long>> getWardOccupancy(
            @Parameter(description = "Ward ID", required = true)
            @PathVariable Integer wardId) {
        
        log.info("Getting current occupancy for ward ID: {}", wardId);
        long occupancy = admissionDetailsService.getCurrentOccupancyByWard(wardId);
        
        return ResponseEntity.ok(ApiResponse.success(occupancy, "Ward occupancy retrieved successfully", "/api/ipd/admissions/occupancy/ward/" + wardId));
    }

    @GetMapping("/long-stay")
    @Operation(summary = "Get long stay patients", description = "Retrieves patients with long stay duration")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Long stay patients retrieved successfully",
            content = @Content(schema = @Schema(implementation = ApiResponse.class)))
    })
    public ResponseEntity<ApiResponse<List<IpdAdmissionDetailsDto>>> getLongStayPatients(
            @Parameter(description = "Cutoff date for long stay", required = true)
            @RequestParam LocalDateTime cutoffDate) {
        
        log.info("Fetching long stay patients with cutoff date: {}", cutoffDate);
        List<IpdAdmissionDetailsDto> admissions = admissionDetailsService.getLongStayPatients(cutoffDate);
        
        return ResponseEntity.ok(ApiResponse.success(admissions, "Long stay patients retrieved successfully", "/api/ipd/admissions/long-stay"));
    }

    @GetMapping("/dischargeable")
    @Operation(summary = "Get dischargeable patients", description = "Retrieves patients who can be discharged")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Dischargeable patients retrieved successfully",
            content = @Content(schema = @Schema(implementation = ApiResponse.class)))
    })
    public ResponseEntity<ApiResponse<List<IpdAdmissionDetailsDto>>> getDischargeablePatients(
            @Parameter(description = "Cutoff date", required = true)
            @RequestParam LocalDateTime cutoffDate) {
        
        log.info("Fetching dischargeable patients with cutoff date: {}", cutoffDate);
        List<IpdAdmissionDetailsDto> admissions = admissionDetailsService.getDischargeablePatients(cutoffDate);
        
        return ResponseEntity.ok(ApiResponse.success(admissions, "Dischargeable patients retrieved successfully", "/api/ipd/admissions/dischargeable"));
    }

    @GetMapping("/statistics/doctor-wise")
    @Operation(summary = "Get doctor-wise statistics", description = "Returns doctor-wise statistics for a date range")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Statistics retrieved successfully",
            content = @Content(schema = @Schema(implementation = ApiResponse.class)))
    })
    public ResponseEntity<ApiResponse<List<Object[]>>> getDoctorWiseStatistics(
            @Parameter(description = "Start date", required = true)
            @RequestParam LocalDateTime startDate,
            
            @Parameter(description = "End date", required = true)
            @RequestParam LocalDateTime endDate) {
        
        log.info("Getting doctor-wise statistics for date range: {} to {}", startDate, endDate);
        List<Object[]> statistics = admissionDetailsService.getDoctorWiseStatistics(startDate, endDate);
        
        return ResponseEntity.ok(ApiResponse.success(statistics, "Doctor-wise statistics retrieved successfully", "/api/ipd/admissions/statistics/doctor-wise"));
    }

    @GetMapping("/statistics/department-wise")
    @Operation(summary = "Get department-wise statistics", description = "Returns department-wise statistics for a date range")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Statistics retrieved successfully",
            content = @Content(schema = @Schema(implementation = ApiResponse.class)))
    })
    public ResponseEntity<ApiResponse<List<Object[]>>> getDepartmentWiseStatistics(
            @Parameter(description = "Start date", required = true)
            @RequestParam LocalDateTime startDate,
            
            @Parameter(description = "End date", required = true)
            @RequestParam LocalDateTime endDate) {
        
        log.info("Getting department-wise statistics for date range: {} to {}", startDate, endDate);
        List<Object[]> statistics = admissionDetailsService.getDepartmentWiseStatistics(startDate, endDate);
        
        return ResponseEntity.ok(ApiResponse.success(statistics, "Department-wise statistics retrieved successfully", "/api/ipd/admissions/statistics/department-wise"));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update IPD admission", description = "Updates IPD admission details")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "IPD admission updated successfully",
            content = @Content(schema = @Schema(implementation = ApiResponse.class))),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid input data"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "IPD admission not found"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "409", description = "IPD admission data conflict")
    })
    public ResponseEntity<ApiResponse<IpdAdmissionDetailsDto>> updateAdmission(
            @Parameter(description = "IPD admission ID", required = true)
            @PathVariable Long id,
            
            @Valid @RequestBody IpdAdmissionDetailsDto admissionDetailsDto,
            @RequestHeader("X-User-Id") String userId) {
        
        log.info("Updating IPD admission with ID: {} by user: {}", id, userId);
        IpdAdmissionDetailsDto updatedAdmission = admissionDetailsService.updateAdmission(id, admissionDetailsDto, userId);
        
        return ResponseEntity.ok(ApiResponse.success(updatedAdmission, "IPD admission updated successfully", "/api/ipd/admissions/" + id));
    }

    @PutMapping("/{id}/discharge")
    @Operation(summary = "Discharge patient", description = "Discharges a patient from IPD")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Patient discharged successfully",
            content = @Content(schema = @Schema(implementation = ApiResponse.class))),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid input data"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "IPD admission not found"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "409", description = "Patient cannot be discharged")
    })
    public ResponseEntity<ApiResponse<IpdAdmissionDetailsDto>> dischargePatient(
            @Parameter(description = "IPD admission ID", required = true)
            @PathVariable Long id,
            
            @Parameter(description = "Discharged by user ID", required = true)
            @RequestParam Integer dischargedBy,
            
            @Parameter(description = "Discharge date", required = true)
            @RequestParam LocalDateTime dischargeDate) {
        
        log.info("Discharging patient with admission ID: {} by user: {}", id, dischargedBy);
        IpdAdmissionDetailsDto updatedAdmission = admissionDetailsService.dischargePatient(id, dischargedBy, dischargeDate);
        
        return ResponseEntity.ok(ApiResponse.success(updatedAdmission, "Patient discharged successfully", "/api/ipd/admissions/" + id + "/discharge"));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete IPD admission", description = "Deletes an IPD admission")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "IPD admission deleted successfully",
            content = @Content(schema = @Schema(implementation = ApiResponse.class))),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "IPD admission not found")
    })
    public ResponseEntity<ApiResponse<Void>> deleteAdmission(
            @Parameter(description = "IPD admission ID", required = true)
            @PathVariable Long id) {
        
        log.info("Deleting IPD admission with ID: {}", id);
        admissionDetailsService.deleteAdmission(id);
        
        return ResponseEntity.ok(ApiResponse.success(null, "IPD admission deleted successfully", "/api/ipd/admissions/" + id));
    }
}
