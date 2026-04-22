package com.hms.hospital.controller;

import com.hms.common.dto.ApiResponse;
import com.hms.hospital.dto.HospitalDetailsCreateDto;
import com.hms.hospital.dto.HospitalDetailsDto;
import com.hms.hospital.dto.HospitalDetailsUpdateDto;
import com.hms.hospital.service.HospitalDetailsService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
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
@RequestMapping("/api/v1/hospitals")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Hospital Management", description = "APIs for managing hospital details")
public class HospitalDetailsController {

    private final HospitalDetailsService hospitalDetailsService;

    @Operation(summary = "Create a new hospital", description = "Creates a new hospital with the provided details")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "201", description = "Hospital created successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid input"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "409", description = "Hospital already exists")
    })
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<HospitalDetailsDto>> createHospital(
            @Valid @RequestBody HospitalDetailsCreateDto hospitalCreateDto,
            @RequestHeader(value = "X-User-Id", defaultValue = "system") String userId) {
        
        log.info("Request to create hospital: {}", hospitalCreateDto.getHospitalName());
        ApiResponse<HospitalDetailsDto> response = hospitalDetailsService.createHospital(hospitalCreateDto, userId);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @Operation(summary = "Get hospital by ID", description = "Retrieves hospital details by its ID")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Hospital found"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Hospital not found")
    })
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'HOSPITAL_MANAGER', 'DOCTOR', 'STAFF')")
    public ResponseEntity<ApiResponse<HospitalDetailsDto>> getHospitalById(
            @Parameter(description = "Hospital ID") @PathVariable Long id) {
        
        log.info("Request to get hospital by ID: {}", id);
        ApiResponse<HospitalDetailsDto> response = hospitalDetailsService.getHospitalById(id);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get hospital by HUID", description = "Retrieves hospital details by its HUID")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Hospital found"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Hospital not found")
    })
    @GetMapping("/huid/{huid}")
    @PreAuthorize("hasAnyRole('ADMIN', 'HOSPITAL_MANAGER', 'DOCTOR', 'STAFF')")
    public ResponseEntity<ApiResponse<HospitalDetailsDto>> getHospitalByHuid(
            @Parameter(description = "Hospital HUID") @PathVariable String huid) {
        
        log.info("Request to get hospital by HUID: {}", huid);
        ApiResponse<HospitalDetailsDto> response = hospitalDetailsService.getHospitalByHuid(huid);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get all hospitals", description = "Retrieves a list of all hospitals")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Hospitals retrieved successfully")
    })
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'HOSPITAL_MANAGER', 'DOCTOR', 'STAFF')")
    public ResponseEntity<ApiResponse<List<HospitalDetailsDto>>> getAllHospitals() {
        
        log.info("Request to get all hospitals");
        ApiResponse<List<HospitalDetailsDto>> response = hospitalDetailsService.getAllHospitals();
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get hospitals with pagination", description = "Retrieves hospitals with pagination support")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Hospitals retrieved successfully")
    })
    @GetMapping("/paginated")
    @PreAuthorize("hasAnyRole('ADMIN', 'HOSPITAL_MANAGER', 'DOCTOR', 'STAFF')")
    public ResponseEntity<ApiResponse<Page<HospitalDetailsDto>>> getAllHospitalsPaginated(
            @Parameter(description = "Page number (0-based)") @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Page size") @RequestParam(defaultValue = "10") int size,
            @Parameter(description = "Sort field") @RequestParam(defaultValue = "hospitalName") String sortBy,
            @Parameter(description = "Sort direction") @RequestParam(defaultValue = "asc") String sortDir) {
        
        log.info("Request to get paginated hospitals - page: {}, size: {}, sortBy: {}, sortDir: {}", 
                page, size, sortBy, sortDir);
        
        Sort sort = sortDir.equalsIgnoreCase("desc") ? 
                Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page, size, sort);
        
        ApiResponse<Page<HospitalDetailsDto>> response = hospitalDetailsService.getAllHospitals(pageable);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get active hospitals", description = "Retrieves a list of active hospitals")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Active hospitals retrieved successfully")
    })
    @GetMapping("/active")
    @PreAuthorize("hasAnyRole('ADMIN', 'HOSPITAL_MANAGER', 'DOCTOR', 'STAFF')")
    public ResponseEntity<ApiResponse<List<HospitalDetailsDto>>> getActiveHospitals() {
        
        log.info("Request to get active hospitals");
        ApiResponse<List<HospitalDetailsDto>> response = hospitalDetailsService.getActiveHospitals();
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Search hospitals", description = "Searches hospitals by name or short name")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Hospitals searched successfully")
    })
    @GetMapping("/search")
    @PreAuthorize("hasAnyRole('ADMIN', 'HOSPITAL_MANAGER', 'DOCTOR', 'STAFF')")
    public ResponseEntity<ApiResponse<List<HospitalDetailsDto>>> searchHospitals(
            @Parameter(description = "Search keyword") @RequestParam String keyword) {
        
        log.info("Request to search hospitals with keyword: {}", keyword);
        ApiResponse<List<HospitalDetailsDto>> response = hospitalDetailsService.searchHospitals(keyword);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get hospitals by establishment year", description = "Retrieves hospitals established in a specific year")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Hospitals retrieved successfully")
    })
    @GetMapping("/established/{year}")
    @PreAuthorize("hasAnyRole('ADMIN', 'HOSPITAL_MANAGER', 'DOCTOR', 'STAFF')")
    public ResponseEntity<ApiResponse<List<HospitalDetailsDto>>> getHospitalsByEstablishedYear(
            @Parameter(description = "Establishment year") @PathVariable Integer year) {
        
        log.info("Request to get hospitals established in year: {}", year);
        ApiResponse<List<HospitalDetailsDto>> response = hospitalDetailsService.getHospitalsByEstablishedYear(year);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Update hospital", description = "Updates an existing hospital")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Hospital updated successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid input"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Hospital not found"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "409", description = "Hospital already exists")
    })
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<HospitalDetailsDto>> updateHospital(
            @Parameter(description = "Hospital ID") @PathVariable Long id,
            @Valid @RequestBody HospitalDetailsUpdateDto hospitalUpdateDto,
            @RequestHeader(value = "X-User-Id", defaultValue = "system") String userId) {
        
        log.info("Request to update hospital with ID: {}", id);
        ApiResponse<HospitalDetailsDto> response = hospitalDetailsService.updateHospital(id, hospitalUpdateDto, userId);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Delete hospital", description = "Deletes a hospital by its ID")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Hospital deleted successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Hospital not found")
    })
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Void>> deleteHospital(
            @Parameter(description = "Hospital ID") @PathVariable Long id) {
        
        log.info("Request to delete hospital with ID: {}", id);
        ApiResponse<Void> response = hospitalDetailsService.deleteHospital(id);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Soft delete hospital", description = "Soft deletes a hospital by its ID")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Hospital soft deleted successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Hospital not found")
    })
    @PatchMapping("/{id}/soft-delete")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Void>> softDeleteHospital(
            @Parameter(description = "Hospital ID") @PathVariable Long id,
            @RequestHeader(value = "X-User-Id", defaultValue = "system") String userId) {
        
        log.info("Request to soft delete hospital with ID: {}", id);
        ApiResponse<Void> response = hospitalDetailsService.softDeleteHospital(id, userId);
        return ResponseEntity.ok(response);
    }
}
