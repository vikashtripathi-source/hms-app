package com.hms.hospital.controller;

import com.hms.common.dto.ApiResponse;
import com.hms.hospital.dto.DepartmentCreateDto;
import com.hms.hospital.dto.DepartmentDto;
import com.hms.hospital.dto.DepartmentUpdateDto;
import com.hms.hospital.service.DepartmentService;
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
@RequestMapping("/api/v1/departments")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Department Management", description = "APIs for managing hospital departments")
public class DepartmentController {

    private final DepartmentService departmentService;

    @Operation(summary = "Create a new department", description = "Creates a new department with the provided details")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "201", description = "Department created successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid input"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "409", description = "Department already exists")
    })
    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'HOSPITAL_MANAGER')")
    public ResponseEntity<ApiResponse<DepartmentDto>> createDepartment(
            @Valid @RequestBody DepartmentCreateDto departmentCreateDto,
            @RequestHeader(value = "X-User-Id", defaultValue = "system") String userId) {
        
        log.info("Request to create department: {}", departmentCreateDto.getDeptName());
        ApiResponse<DepartmentDto> response = departmentService.createDepartment(departmentCreateDto, userId);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @Operation(summary = "Get department by ID", description = "Retrieves department details by its ID")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Department found"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Department not found")
    })
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'HOSPITAL_MANAGER', 'DOCTOR', 'STAFF')")
    public ResponseEntity<ApiResponse<DepartmentDto>> getDepartmentById(
            @Parameter(description = "Department ID") @PathVariable Long id) {
        
        log.info("Request to get department by ID: {}", id);
        ApiResponse<DepartmentDto> response = departmentService.getDepartmentById(id);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get department by code", description = "Retrieves department details by its code")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Department found"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Department not found")
    })
    @GetMapping("/code/{deptCode}")
    @PreAuthorize("hasAnyRole('ADMIN', 'HOSPITAL_MANAGER', 'DOCTOR', 'STAFF')")
    public ResponseEntity<ApiResponse<DepartmentDto>> getDepartmentByCode(
            @Parameter(description = "Department code") @PathVariable String deptCode) {
        
        log.info("Request to get department by code: {}", deptCode);
        ApiResponse<DepartmentDto> response = departmentService.getDepartmentByCode(deptCode);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get all departments", description = "Retrieves a list of all departments")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Departments retrieved successfully")
    })
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'HOSPITAL_MANAGER', 'DOCTOR', 'STAFF')")
    public ResponseEntity<ApiResponse<List<DepartmentDto>>> getAllDepartments() {
        
        log.info("Request to get all departments");
        ApiResponse<List<DepartmentDto>> response = departmentService.getAllDepartments();
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get all departments", description = "Retrieves a list of all departments")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Departments retrieved successfully")
    })
    @GetMapping("/all")
    @PreAuthorize("hasAnyRole('ADMIN', 'HOSPITAL_MANAGER', 'DOCTOR', 'STAFF')")
    public ResponseEntity<ApiResponse<List<DepartmentDto>>> getAllDepartment() {
        
        log.info("Request to get all departments");
        ApiResponse<List<DepartmentDto>> response = departmentService.getAllDepartment();
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get departments with pagination", description = "Retrieves departments with pagination support")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Departments retrieved successfully")
    })
    @GetMapping("/paginated")
    @PreAuthorize("hasAnyRole('ADMIN', 'HOSPITAL_MANAGER', 'DOCTOR', 'STAFF')")
    public ResponseEntity<ApiResponse<Page<DepartmentDto>>> getAllDepartmentsPaginated(
            @Parameter(description = "Page number (0-based)") @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Page size") @RequestParam(defaultValue = "10") int size,
            @Parameter(description = "Sort field") @RequestParam(defaultValue = "deptName") String sortBy,
            @Parameter(description = "Sort direction") @RequestParam(defaultValue = "asc") String sortDir) {
        
        log.info("Request to get paginated departments - page: {}, size: {}, sortBy: {}, sortDir: {}", 
                page, size, sortBy, sortDir);
        
        Sort sort = sortDir.equalsIgnoreCase("desc") ? 
                Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page, size, sort);
        
        ApiResponse<Page<DepartmentDto>> response = departmentService.getAllDepartments(pageable);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Search departments", description = "Searches departments by name or code")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Departments searched successfully")
    })
    @GetMapping("/search")
    @PreAuthorize("hasAnyRole('ADMIN', 'HOSPITAL_MANAGER', 'DOCTOR', 'STAFF')")
    public ResponseEntity<ApiResponse<List<DepartmentDto>>> searchDepartments(
            @Parameter(description = "Search keyword") @RequestParam String keyword) {
        
        log.info("Request to search departments with keyword: {}", keyword);
        ApiResponse<List<DepartmentDto>> response = departmentService.searchDepartments(keyword);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Update department", description = "Updates an existing department")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Department updated successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid input"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Department not found"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "409", description = "Department already exists")
    })
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'HOSPITAL_MANAGER')")
    public ResponseEntity<ApiResponse<DepartmentDto>> updateDepartment(
            @Parameter(description = "Department ID") @PathVariable Long id,
            @Valid @RequestBody DepartmentUpdateDto departmentUpdateDto,
            @RequestHeader(value = "X-User-Id", defaultValue = "system") String userId) {
        
        log.info("Request to update department with ID: {}", id);
        ApiResponse<DepartmentDto> response = departmentService.updateDepartment(id, departmentUpdateDto, userId);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Delete department", description = "Deletes a department by its ID")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Department deleted successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Department not found")
    })
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Void>> deleteDepartment(
            @Parameter(description = "Department ID") @PathVariable Long id) {
        
        log.info("Request to delete department with ID: {}", id);
        ApiResponse<Void> response = departmentService.deleteDepartment(id);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Soft delete department", description = "Soft deletes a department by its ID")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Department soft deleted successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Department not found")
    })
    @PatchMapping("/{id}/soft-delete")
    @PreAuthorize("hasAnyRole('ADMIN', 'HOSPITAL_MANAGER')")
    public ResponseEntity<ApiResponse<Void>> softDeleteDepartment(
            @Parameter(description = "Department ID") @PathVariable Long id,
            @RequestHeader(value = "X-User-Id", defaultValue = "system") String userId) {
        
        log.info("Request to soft delete department with ID: {}", id);
        ApiResponse<Void> response = departmentService.softDeleteDepartment(id, userId);
        return ResponseEntity.ok(response);
    }
}
