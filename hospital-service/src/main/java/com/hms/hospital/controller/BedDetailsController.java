package com.hms.hospital.controller;

import com.hms.common.dto.ApiResponse;
import com.hms.hospital.dto.BedDetailsCreateDto;
import com.hms.hospital.dto.BedDetailsDto;
import com.hms.hospital.dto.BedDetailsUpdateDto;
import com.hms.hospital.entity.BedDetails;
import com.hms.hospital.service.BedDetailsService;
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
@RequestMapping("/api/v1/beds")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Bed Management", description = "APIs for managing hospital beds")
public class BedDetailsController {

    private final BedDetailsService bedDetailsService;

    @Operation(summary = "Create a new bed", description = "Creates a new bed with provided details")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "201", description = "Bed created successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid input"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "409", description = "Bed already exists")
    })
    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'HOSPITAL_MANAGER')")
    public ResponseEntity<ApiResponse<BedDetailsDto>> createBed(
            @Valid @RequestBody BedDetailsCreateDto bedCreateDto,
            @RequestHeader(value = "X-User-Id", defaultValue = "system") String userId) {
        
        log.info("Request to create bed: {}", bedCreateDto.getBedNumber());
        ApiResponse<BedDetailsDto> response = bedDetailsService.createBed(bedCreateDto, userId);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @Operation(summary = "Get bed by ID", description = "Retrieves bed details by its ID")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Bed found"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Bed not found")
    })
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'HOSPITAL_MANAGER', 'DOCTOR', 'STAFF')")
    public ResponseEntity<ApiResponse<BedDetailsDto>> getBedById(
            @Parameter(description = "Bed ID") @PathVariable Long id) {
        
        log.info("Request to get bed by ID: {}", id);
        ApiResponse<BedDetailsDto> response = bedDetailsService.getBedById(id);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get bed by number", description = "Retrieves bed details by its number")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Bed found"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Bed not found")
    })
    @GetMapping("/number/{bedNumber}")
    @PreAuthorize("hasAnyRole('ADMIN', 'HOSPITAL_MANAGER', 'DOCTOR', 'STAFF')")
    public ResponseEntity<ApiResponse<BedDetailsDto>> getBedByNumber(
            @Parameter(description = "Bed number") @PathVariable String bedNumber) {
        
        log.info("Request to get bed by number: {}", bedNumber);
        ApiResponse<BedDetailsDto> response = bedDetailsService.getBedByNumber(bedNumber);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get all beds", description = "Retrieves a list of all beds")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Beds retrieved successfully")
    })
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'HOSPITAL_MANAGER', 'DOCTOR', 'STAFF')")
    public ResponseEntity<ApiResponse<List<BedDetailsDto>>> getAllBeds() {
        
        log.info("Request to get all beds");
        ApiResponse<List<BedDetailsDto>> response = bedDetailsService.getAllBeds();
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get beds with pagination", description = "Retrieves beds with pagination support")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Beds retrieved successfully")
    })
    @GetMapping("/paginated")
    @PreAuthorize("hasAnyRole('ADMIN', 'HOSPITAL_MANAGER', 'DOCTOR', 'STAFF')")
    public ResponseEntity<ApiResponse<Page<BedDetailsDto>>> getAllBedsPaginated(
            @Parameter(description = "Page number (0-based)") @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Page size") @RequestParam(defaultValue = "10") int size,
            @Parameter(description = "Sort field") @RequestParam(defaultValue = "bedNumber") String sortBy,
            @Parameter(description = "Sort direction") @RequestParam(defaultValue = "asc") String sortDir) {
        
        log.info("Request to get paginated beds - page: {}, size: {}, sortBy: {}, sortDir: {}", 
                page, size, sortBy, sortDir);
        
        Sort sort = sortDir.equalsIgnoreCase("desc") ? 
                Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page, size, sort);
        
        ApiResponse<Page<BedDetailsDto>> response = bedDetailsService.getAllBeds(pageable);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get active beds", description = "Retrieves a list of active beds")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Active beds retrieved successfully")
    })
    @GetMapping("/active")
    @PreAuthorize("hasAnyRole('ADMIN', 'HOSPITAL_MANAGER', 'DOCTOR', 'STAFF')")
    public ResponseEntity<ApiResponse<List<BedDetailsDto>>> getActiveBeds() {
        
        log.info("Request to get active beds");
        ApiResponse<List<BedDetailsDto>> response = bedDetailsService.getActiveBeds();
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get beds by ward room", description = "Retrieves beds by ward room ID")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Beds retrieved successfully")
    })
    @GetMapping("/ward-room/{wardRoomId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'HOSPITAL_MANAGER', 'DOCTOR', 'STAFF')")
    public ResponseEntity<ApiResponse<List<BedDetailsDto>>> getBedsByWardRoom(
            @Parameter(description = "Ward room ID") @PathVariable Integer wardRoomId) {
        
        log.info("Request to get beds for ward room: {}", wardRoomId);
        ApiResponse<List<BedDetailsDto>> response = bedDetailsService.getBedsByWardRoom(wardRoomId);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get beds by status", description = "Retrieves beds by status")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Beds retrieved successfully")
    })
    @GetMapping("/status/{bedStatus}")
    @PreAuthorize("hasAnyRole('ADMIN', 'HOSPITAL_MANAGER', 'DOCTOR', 'STAFF')")
    public ResponseEntity<ApiResponse<List<BedDetailsDto>>> getBedsByStatus(
            @Parameter(description = "Bed status") @PathVariable BedDetails.BedStatusEnum bedStatus) {
        
        log.info("Request to get beds with status: {}", bedStatus);
        ApiResponse<List<BedDetailsDto>> response = bedDetailsService.getBedsByStatus(bedStatus);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get beds by ward room and status", description = "Retrieves beds by ward room ID and status")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Beds retrieved successfully")
    })
    @GetMapping("/ward-room/{wardRoomId}/status/{bedStatus}")
    @PreAuthorize("hasAnyRole('ADMIN', 'HOSPITAL_MANAGER', 'DOCTOR', 'STAFF')")
    public ResponseEntity<ApiResponse<List<BedDetailsDto>>> getBedsByWardRoomAndStatus(
            @Parameter(description = "Ward room ID") @PathVariable Integer wardRoomId,
            @Parameter(description = "Bed status") @PathVariable BedDetails.BedStatusEnum bedStatus) {
        
        log.info("Request to get beds for ward room: {} with status: {}", wardRoomId, bedStatus);
        ApiResponse<List<BedDetailsDto>> response = bedDetailsService.getBedsByWardRoomAndStatus(wardRoomId, bedStatus);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Search beds", description = "Searches beds by bed number")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Beds searched successfully")
    })
    @GetMapping("/search")
    @PreAuthorize("hasAnyRole('ADMIN', 'HOSPITAL_MANAGER', 'DOCTOR', 'STAFF')")
    public ResponseEntity<ApiResponse<List<BedDetailsDto>>> searchBeds(
            @Parameter(description = "Search keyword") @RequestParam String keyword) {
        
        log.info("Request to search beds with keyword: {}", keyword);
        ApiResponse<List<BedDetailsDto>> response = bedDetailsService.searchBeds(keyword);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get active beds count", description = "Returns count of active beds")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Count retrieved successfully")
    })
    @GetMapping("/count/active")
    @PreAuthorize("hasAnyRole('ADMIN', 'HOSPITAL_MANAGER', 'DOCTOR', 'STAFF')")
    public ResponseEntity<ApiResponse<Long>> getActiveBedsCount() {
        
        log.info("Request to count active beds");
        ApiResponse<Long> response = bedDetailsService.getActiveBedsCount();
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get beds count by status", description = "Returns count of beds by status")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Count retrieved successfully")
    })
    @GetMapping("/count/status/{bedStatus}")
    @PreAuthorize("hasAnyRole('ADMIN', 'HOSPITAL_MANAGER', 'DOCTOR', 'STAFF')")
    public ResponseEntity<ApiResponse<Long>> getBedsCountByStatus(
            @Parameter(description = "Bed status") @PathVariable BedDetails.BedStatusEnum bedStatus) {
        
        log.info("Request to count beds with status: {}", bedStatus);
        ApiResponse<Long> response = bedDetailsService.getBedsCountByStatus(bedStatus);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get beds count by ward room", description = "Returns count of beds by ward room")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Count retrieved successfully")
    })
    @GetMapping("/count/ward-room/{wardRoomId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'HOSPITAL_MANAGER', 'DOCTOR', 'STAFF')")
    public ResponseEntity<ApiResponse<Long>> getBedsCountByWardRoom(
            @Parameter(description = "Ward room ID") @PathVariable Integer wardRoomId) {
        
        log.info("Request to count beds for ward room: {}", wardRoomId);
        ApiResponse<Long> response = bedDetailsService.getBedsCountByWardRoom(wardRoomId);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Update bed", description = "Updates an existing bed")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Bed updated successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid input"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Bed not found"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "409", description = "Bed already exists")
    })
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'HOSPITAL_MANAGER')")
    public ResponseEntity<ApiResponse<BedDetailsDto>> updateBed(
            @Parameter(description = "Bed ID") @PathVariable Long id,
            @Valid @RequestBody BedDetailsUpdateDto bedUpdateDto,
            @RequestHeader(value = "X-User-Id", defaultValue = "system") String userId) {
        
        log.info("Request to update bed with ID: {}", id);
        ApiResponse<BedDetailsDto> response = bedDetailsService.updateBed(id, bedUpdateDto, userId);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Delete bed", description = "Deletes a bed by its ID")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Bed deleted successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Bed not found")
    })
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Void>> deleteBed(
            @Parameter(description = "Bed ID") @PathVariable Long id) {
        
        log.info("Request to delete bed with ID: {}", id);
        ApiResponse<Void> response = bedDetailsService.deleteBed(id);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Soft delete bed", description = "Soft deletes a bed by its ID")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Bed soft deleted successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Bed not found")
    })
    @PatchMapping("/{id}/soft-delete")
    @PreAuthorize("hasAnyRole('ADMIN', 'HOSPITAL_MANAGER')")
    public ResponseEntity<ApiResponse<Void>> softDeleteBed(
            @Parameter(description = "Bed ID") @PathVariable Long id,
            @RequestHeader(value = "X-User-Id", defaultValue = "system") String userId) {
        
        log.info("Request to soft delete bed with ID: {}", id);
        ApiResponse<Void> response = bedDetailsService.softDeleteBed(id, userId);
        return ResponseEntity.ok(response);
    }
}
