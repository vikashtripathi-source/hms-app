package com.hms.staff.controller;

import com.hms.common.dto.ApiResponse;
import com.hms.staff.dto.StaffDto;
import com.hms.staff.service.StaffService;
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
@RequestMapping("/api/staff")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Staff Management", description = "APIs for managing staff members")
public class StaffController {

    private final StaffService staffService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Create a new staff member", description = "Creates a new staff member in the system")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "201", description = "Staff member created successfully",
            content = @Content(schema = @Schema(implementation = com.hms.common.dto.ApiResponse.class))),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid input data"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "409", description = "Staff member already exists")
    })
    public ResponseEntity<ApiResponse<StaffDto>> createStaff(
            @Valid @RequestBody StaffDto staffDto,
            @RequestHeader("X-User-Id") String userId) {
        
        log.info("Creating new staff member by user: {}", userId);
        StaffDto createdStaff = staffService.createStaff(staffDto, userId);
        
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.created(createdStaff, "Staff member created successfully", "/api/staff"));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get staff member by ID", description = "Retrieves staff member details by their ID")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Staff member found",
            content = @Content(schema = @Schema(implementation = com.hms.common.dto.ApiResponse.class))),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Staff member not found")
    })
    public ResponseEntity<ApiResponse<StaffDto>> getStaffById(
            @Parameter(description = "Staff member ID", required = true)
            @PathVariable Long id) {
        
        log.info("Fetching staff member with ID: {}", id);
        StaffDto staff = staffService.getStaffById(id);
        
        return ResponseEntity.ok(ApiResponse.success(staff, "Staff member retrieved successfully", "/api/staff/" + id));
    }

    @GetMapping("/uuid/{uuid}")
    @Operation(summary = "Get staff member by UUID", description = "Retrieves staff member details by their UUID")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Staff member found",
            content = @Content(schema = @Schema(implementation = com.hms.common.dto.ApiResponse.class))),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Staff member not found")
    })
    public ResponseEntity<ApiResponse<StaffDto>> getStaffByUuid(
            @Parameter(description = "Staff member UUID", required = true)
            @PathVariable String uuid) {
        
        log.info("Fetching staff member with UUID: {}", uuid);
        StaffDto staff = staffService.getStaffByUuid(uuid);
        
        return ResponseEntity.ok(ApiResponse.success(staff, "Staff member retrieved successfully", "/api/staff/uuid/" + uuid));
    }

    @GetMapping("/search")
    @Operation(summary = "Search staff members", description = "Search staff members by various criteria with pagination")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Search completed successfully",
            content = @Content(schema = @Schema(implementation = com.hms.common.dto.ApiResponse.class)))
    })
    public ResponseEntity<ApiResponse<Page<StaffDto>>> searchStaff(
            @Parameter(description = "First name to search")
            @RequestParam(required = false) String firstName,
            
            @Parameter(description = "Last name to search")
            @RequestParam(required = false) String lastName,
            
            @Parameter(description = "Email to search")
            @RequestParam(required = false) String email,
            
            @Parameter(description = "Phone number to search")
            @RequestParam(required = false) String phone,
            
            @Parameter(description = "Role ID filter")
            @RequestParam(required = false) Integer roleId,
            
            @Parameter(description = "Department ID filter")
            @RequestParam(required = false) Integer departmentId,
            
            @Parameter(description = "Employment status filter")
            @RequestParam(required = false) String employmentStatus,
            
            @Parameter(description = "Page number (0-based)", example = "0")
            @RequestParam(defaultValue = "0") int page,
            
            @Parameter(description = "Page size", example = "10")
            @RequestParam(defaultValue = "10") int size,
            
            @Parameter(description = "Sort field", example = "firstName")
            @RequestParam(defaultValue = "firstName") String sortBy,
            
            @Parameter(description = "Sort direction (asc/desc)", example = "asc")
            @RequestParam(defaultValue = "asc") String sortDir) {
        
        log.info("Searching staff members with criteria");
        Page<StaffDto> staff = staffService.searchStaff(firstName, lastName, email, phone, roleId, departmentId, employmentStatus, page, size, sortBy, sortDir);
        
        return ResponseEntity.ok(ApiResponse.success(staff, "Search completed successfully", "/api/staff/search"));
    }

    @GetMapping("/quick-search")
    @Operation(summary = "Quick search staff members", description = "Quick search staff members by name, email, phone, or UUID")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Quick search completed successfully",
            content = @Content(schema = @Schema(implementation = com.hms.common.dto.ApiResponse.class)))
    })
    public ResponseEntity<ApiResponse<List<StaffDto>>> quickSearch(
            @Parameter(description = "Search term", required = true)
            @RequestParam String searchTerm) {
        
        log.info("Quick searching staff members with term: {}", searchTerm);
        List<StaffDto> staff = staffService.quickSearch(searchTerm);
        
        return ResponseEntity.ok(ApiResponse.success(staff, "Quick search completed successfully", "/api/staff/quick-search"));
    }

    @GetMapping("/role/{roleId}")
    @Operation(summary = "Get staff members by role", description = "Retrieves staff members by their role")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Staff members retrieved successfully",
            content = @Content(schema = @Schema(implementation = com.hms.common.dto.ApiResponse.class)))
    })
    public ResponseEntity<ApiResponse<List<StaffDto>>> getStaffByRole(
            @Parameter(description = "Role ID", required = true)
            @PathVariable Integer roleId) {
        
        log.info("Fetching staff members by role ID: {}", roleId);
        List<StaffDto> staff = staffService.getStaffByRole(roleId);
        
        return ResponseEntity.ok(ApiResponse.success(staff, "Staff members retrieved successfully", "/api/staff/role/" + roleId));
    }

    @GetMapping("/department/{departmentId}")
    @Operation(summary = "Get staff members by department", description = "Retrieves staff members by their department")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Staff members retrieved successfully",
            content = @Content(schema = @Schema(implementation = com.hms.common.dto.ApiResponse.class)))
    })
    public ResponseEntity<ApiResponse<List<StaffDto>>> getStaffByDepartment(
            @Parameter(description = "Department ID", required = true)
            @PathVariable Integer departmentId) {
        
        log.info("Fetching staff members by department ID: {}", departmentId);
        List<StaffDto> staff = staffService.getStaffByDepartment(departmentId);
        
        return ResponseEntity.ok(ApiResponse.success(staff, "Staff members retrieved successfully", "/api/staff/department/" + departmentId));
    }

    @GetMapping("/employment-status/{status}")
    @Operation(summary = "Get staff members by employment status", description = "Retrieves staff members by their employment status")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Staff members retrieved successfully",
            content = @Content(schema = @Schema(implementation = com.hms.common.dto.ApiResponse.class)))
    })
    public ResponseEntity<ApiResponse<List<StaffDto>>> getStaffByEmploymentStatus(
            @Parameter(description = "Employment status", required = true)
            @PathVariable String status) {
        
        log.info("Fetching staff members by employment status: {}", status);
        List<StaffDto> staff = staffService.getStaffByEmploymentStatus(status);
        
        return ResponseEntity.ok(ApiResponse.success(staff, "Staff members retrieved successfully", "/api/staff/employment-status/" + status));
    }

    @GetMapping("/joining-date-range")
    @Operation(summary = "Get staff members by joining date range", description = "Retrieves staff members who joined within a date range")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Staff members retrieved successfully",
            content = @Content(schema = @Schema(implementation = com.hms.common.dto.ApiResponse.class)))
    })
    public ResponseEntity<ApiResponse<List<StaffDto>>> getStaffByJoiningDateRange(
            @Parameter(description = "Start date", required = true)
            @RequestParam LocalDate startDate,
            
            @Parameter(description = "End date", required = true)
            @RequestParam LocalDate endDate) {
        
        log.info("Fetching staff members by joining date range: {} to {}", startDate, endDate);
        List<StaffDto> staff = staffService.getStaffByJoiningDateRange(startDate, endDate);
        
        return ResponseEntity.ok(ApiResponse.success(staff, "Staff members retrieved successfully", "/api/staff/joining-date-range"));
    }

    @GetMapping("/role-department")
    @Operation(summary = "Get staff members by role and department", description = "Retrieves staff members by their role and department")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Staff members retrieved successfully",
            content = @Content(schema = @Schema(implementation = com.hms.common.dto.ApiResponse.class)))
    })
    public ResponseEntity<ApiResponse<List<StaffDto>>> getStaffByRoleAndDepartment(
            @Parameter(description = "Role ID", required = true)
            @RequestParam Integer roleId,
            
            @Parameter(description = "Department ID", required = true)
            @RequestParam Integer departmentId) {
        
        log.info("Fetching staff members by role ID: {} and department ID: {}", roleId, departmentId);
        List<StaffDto> staff = staffService.getStaffByRoleAndDepartment(roleId, departmentId);
        
        return ResponseEntity.ok(ApiResponse.success(staff, "Staff members retrieved successfully", "/api/staff/role-department"));
    }

    
    @GetMapping("/count/active")
    @Operation(summary = "Get active staff count", description = "Returns count of active staff members")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Count retrieved successfully",
            content = @Content(schema = @Schema(implementation = com.hms.common.dto.ApiResponse.class)))
    })
    public ResponseEntity<ApiResponse<Long>> getActiveStaffCount() {
        log.info("Counting active staff members");
        long count = staffService.getActiveStaffCount();
        
        return ResponseEntity.ok(ApiResponse.success(count, "Active staff count retrieved successfully", "/api/staff/count/active"));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update staff member", description = "Updates staff member details")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Staff member updated successfully",
            content = @Content(schema = @Schema(implementation = com.hms.common.dto.ApiResponse.class))),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid input data"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Staff member not found"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "409", description = "Staff member data conflict")
    })
    public ResponseEntity<ApiResponse<StaffDto>> updateStaff(
            @Parameter(description = "Staff member ID", required = true)
            @PathVariable Long id,
            
            @Valid @RequestBody StaffDto staffDto,
            @RequestHeader("X-User-Id") String userId) {
        
        log.info("Updating staff member with ID: {} by user: {}", id, userId);
        StaffDto updatedStaff = staffService.updateStaff(id, staffDto, userId);
        
        return ResponseEntity.ok(ApiResponse.success(updatedStaff, "Staff member updated successfully", "/api/staff/" + id));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete staff member", description = "Deactivates a staff member (soft delete)")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Staff member deactivated successfully",
            content = @Content(schema = @Schema(implementation = com.hms.common.dto.ApiResponse.class))),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Staff member not found")
    })
    public ResponseEntity<ApiResponse<Void>> deleteStaff(
            @Parameter(description = "Staff member ID", required = true)
            @PathVariable Long id) {
        
        log.info("Deactivating staff member with ID: {}", id);
        staffService.deleteStaff(id);
        
        return ResponseEntity.ok(ApiResponse.success(null, "Staff member deactivated successfully", "/api/staff/" + id));
    }
}
