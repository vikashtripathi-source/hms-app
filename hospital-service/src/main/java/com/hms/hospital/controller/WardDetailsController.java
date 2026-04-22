package com.hms.hospital.controller;

import com.hms.common.dto.ApiResponse;
import com.hms.hospital.dto.WardDetailsCreateDto;
import com.hms.hospital.dto.WardDetailsDto;
import com.hms.hospital.dto.WardDetailsUpdateDto;
import com.hms.hospital.entity.WardDetails;
import com.hms.hospital.service.WardDetailsService;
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
@RequestMapping("/api/v1/wards")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Ward Management", description = "APIs for managing hospital wards")
public class WardDetailsController {

    private final WardDetailsService wardDetailsService;

    @Operation(summary = "Create a new ward", description = "Creates a new ward with the provided details")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "201", description = "Ward created successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid input"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "409", description = "Ward already exists")
    })
    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'HOSPITAL_MANAGER')")
    public ResponseEntity<ApiResponse<WardDetailsDto>> createWard(
            @Valid @RequestBody WardDetailsCreateDto wardCreateDto,
            @RequestHeader(value = "X-User-Id", defaultValue = "system") String userId) {
        
        log.info("Request to create ward: {}", wardCreateDto.getWardNumber());
        ApiResponse<WardDetailsDto> response = wardDetailsService.createWard(wardCreateDto, userId);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @Operation(summary = "Get ward by ID", description = "Retrieves ward details by its ID")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Ward found"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Ward not found")
    })
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'HOSPITAL_MANAGER', 'DOCTOR', 'STAFF')")
    public ResponseEntity<ApiResponse<WardDetailsDto>> getWardById(
            @Parameter(description = "Ward ID") @PathVariable Long id) {
        
        log.info("Request to get ward by ID: {}", id);
        ApiResponse<WardDetailsDto> response = wardDetailsService.getWardById(id);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get ward by number", description = "Retrieves ward details by its number")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Ward found"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Ward not found")
    })
    @GetMapping("/number/{wardNumber}")
    @PreAuthorize("hasAnyRole('ADMIN', 'HOSPITAL_MANAGER', 'DOCTOR', 'STAFF')")
    public ResponseEntity<ApiResponse<WardDetailsDto>> getWardByNumber(
            @Parameter(description = "Ward number") @PathVariable String wardNumber) {
        
        log.info("Request to get ward by number: {}", wardNumber);
        ApiResponse<WardDetailsDto> response = wardDetailsService.getWardByNumber(wardNumber);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get all wards", description = "Retrieves a list of all wards")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Wards retrieved successfully")
    })
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'HOSPITAL_MANAGER', 'DOCTOR', 'STAFF')")
    public ResponseEntity<ApiResponse<List<WardDetailsDto>>> getAllWards() {
        
        log.info("Request to get all wards");
        ApiResponse<List<WardDetailsDto>> response = wardDetailsService.getAllWards();
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get wards with pagination", description = "Retrieves wards with pagination support")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Wards retrieved successfully")
    })
    @GetMapping("/paginated")
    @PreAuthorize("hasAnyRole('ADMIN', 'HOSPITAL_MANAGER', 'DOCTOR', 'STAFF')")
    public ResponseEntity<ApiResponse<Page<WardDetailsDto>>> getAllWardsPaginated(
            @Parameter(description = "Page number (0-based)") @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Page size") @RequestParam(defaultValue = "10") int size,
            @Parameter(description = "Sort field") @RequestParam(defaultValue = "wardNumber") String sortBy,
            @Parameter(description = "Sort direction") @RequestParam(defaultValue = "asc") String sortDir) {
        
        log.info("Request to get paginated wards - page: {}, size: {}, sortBy: {}, sortDir: {}", 
                page, size, sortBy, sortDir);
        
        Sort sort = sortDir.equalsIgnoreCase("desc") ? 
                Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page, size, sort);
        
        ApiResponse<Page<WardDetailsDto>> response = wardDetailsService.getAllWards(pageable);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get active wards", description = "Retrieves a list of active wards")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Active wards retrieved successfully")
    })
    @GetMapping("/active")
    @PreAuthorize("hasAnyRole('ADMIN', 'HOSPITAL_MANAGER', 'DOCTOR', 'STAFF')")
    public ResponseEntity<ApiResponse<List<WardDetailsDto>>> getActiveWards() {
        
        log.info("Request to get active wards");
        ApiResponse<List<WardDetailsDto>> response = wardDetailsService.getActiveWards();
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Search wards", description = "Searches wards by name or number")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Wards searched successfully")
    })
    @GetMapping("/search")
    @PreAuthorize("hasAnyRole('ADMIN', 'HOSPITAL_MANAGER', 'DOCTOR', 'STAFF')")
    public ResponseEntity<ApiResponse<List<WardDetailsDto>>> searchWards(
            @Parameter(description = "Search keyword") @RequestParam String keyword) {
        
        log.info("Request to search wards with keyword: {}", keyword);
        ApiResponse<List<WardDetailsDto>> response = wardDetailsService.searchWards(keyword);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get wards by type", description = "Retrieves wards by type")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Wards retrieved successfully")
    })
    @GetMapping("/type/{wardType}")
    @PreAuthorize("hasAnyRole('ADMIN', 'HOSPITAL_MANAGER', 'DOCTOR', 'STAFF')")
    public ResponseEntity<ApiResponse<List<WardDetailsDto>>> getWardsByType(
            @Parameter(description = "Ward type") @PathVariable WardDetails.WardTypeEnum wardType) {
        
        log.info("Request to get wards by type: {}", wardType);
        ApiResponse<List<WardDetailsDto>> response = wardDetailsService.getWardsByType(wardType);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get wards by floor", description = "Retrieves wards by floor number")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Wards retrieved successfully")
    })
    @GetMapping("/floor/{floorNumber}")
    @PreAuthorize("hasAnyRole('ADMIN', 'HOSPITAL_MANAGER', 'DOCTOR', 'STAFF')")
    public ResponseEntity<ApiResponse<List<WardDetailsDto>>> getWardsByFloor(
            @Parameter(description = "Floor number") @PathVariable Short floorNumber) {
        
        log.info("Request to get wards on floor: {}", floorNumber);
        ApiResponse<List<WardDetailsDto>> response = wardDetailsService.getWardsByFloor(floorNumber);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get wards by bed capacity", description = "Retrieves wards within bed capacity range")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Wards retrieved successfully")
    })
    @GetMapping("/capacity")
    @PreAuthorize("hasAnyRole('ADMIN', 'HOSPITAL_MANAGER', 'DOCTOR', 'STAFF')")
    public ResponseEntity<ApiResponse<List<WardDetailsDto>>> getWardsByBedCapacity(
            @Parameter(description = "Minimum beds") @RequestParam Integer minBeds,
            @Parameter(description = "Maximum beds") @RequestParam Integer maxBeds) {
        
        log.info("Request to get wards with bed capacity between {} and {}", minBeds, maxBeds);
        ApiResponse<List<WardDetailsDto>> response = wardDetailsService.getWardsByBedCapacity(minBeds, maxBeds);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get active wards count", description = "Returns count of active wards")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Count retrieved successfully")
    })
    @GetMapping("/count/active")
    @PreAuthorize("hasAnyRole('ADMIN', 'HOSPITAL_MANAGER', 'DOCTOR', 'STAFF')")
    public ResponseEntity<ApiResponse<Long>> getActiveWardsCount() {
        
        log.info("Request to count active wards");
        ApiResponse<Long> response = wardDetailsService.getActiveWardsCount();
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get total bed capacity", description = "Returns total bed capacity of all active wards")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Capacity retrieved successfully")
    })
    @GetMapping("/capacity/total")
    @PreAuthorize("hasAnyRole('ADMIN', 'HOSPITAL_MANAGER', 'DOCTOR', 'STAFF')")
    public ResponseEntity<ApiResponse<Integer>> getTotalBedCapacity() {
        
        log.info("Request to get total bed capacity");
        ApiResponse<Integer> response = wardDetailsService.getTotalBedCapacity();
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Update ward", description = "Updates an existing ward")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Ward updated successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid input"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Ward not found"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "409", description = "Ward already exists")
    })
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'HOSPITAL_MANAGER')")
    public ResponseEntity<ApiResponse<WardDetailsDto>> updateWard(
            @Parameter(description = "Ward ID") @PathVariable Long id,
            @Valid @RequestBody WardDetailsUpdateDto wardUpdateDto,
            @RequestHeader(value = "X-User-Id", defaultValue = "system") String userId) {
        
        log.info("Request to update ward with ID: {}", id);
        ApiResponse<WardDetailsDto> response = wardDetailsService.updateWard(id, wardUpdateDto, userId);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Delete ward", description = "Deletes a ward by its ID")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Ward deleted successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Ward not found")
    })
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Void>> deleteWard(
            @Parameter(description = "Ward ID") @PathVariable Long id) {
        
        log.info("Request to delete ward with ID: {}", id);
        ApiResponse<Void> response = wardDetailsService.deleteWard(id);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Soft delete ward", description = "Soft deletes a ward by its ID")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Ward soft deleted successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Ward not found")
    })
    @PatchMapping("/{id}/soft-delete")
    @PreAuthorize("hasAnyRole('ADMIN', 'HOSPITAL_MANAGER')")
    public ResponseEntity<ApiResponse<Void>> softDeleteWard(
            @Parameter(description = "Ward ID") @PathVariable Long id,
            @RequestHeader(value = "X-User-Id", defaultValue = "system") String userId) {
        
        log.info("Request to soft delete ward with ID: {}", id);
        ApiResponse<Void> response = wardDetailsService.softDeleteWard(id, userId);
        return ResponseEntity.ok(response);
    }
}
