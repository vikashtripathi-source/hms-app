package com.hms.it.controller;

import com.hms.common.dto.ApiResponse;
import com.hms.it.dto.PermissionDto;
import com.hms.it.service.PermissionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/permissions")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Permission Management", description = "APIs for managing system permissions")
@SecurityRequirement(name = "Bearer Authentication")
public class PermissionController {

    private final PermissionService permissionService;

    @Operation(summary = "Create a new permission", description = "Creates a new permission with code and description")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "201", description = "Permission created successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid input"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "409", description = "Permission already exists"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @PostMapping
    @PreAuthorize("hasAuthority('PERMISSION_CREATE')")
    public ResponseEntity<ApiResponse<PermissionDto>> createPermission(
            @Parameter(description = "Permission code") @RequestParam String code,
            @Parameter(description = "Permission description") @RequestParam(required = false) String description,
            @RequestHeader(value = "X-User-Id", defaultValue = "system") String userId) {
        
        log.info("Creating new permission: {}", code);
        ApiResponse<PermissionDto> response = permissionService.createPermission(code, description, userId);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @Operation(summary = "Get permission by ID", description = "Retrieves permission details by its ID")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Permission found"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Permission not found"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('PERMISSION_READ')")
    public ResponseEntity<ApiResponse<PermissionDto>> getPermissionById(
            @Parameter(description = "Permission ID") @PathVariable Long id) {
        
        log.info("Fetching permission with ID: {}", id);
        ApiResponse<PermissionDto> response = permissionService.getPermissionById(id);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get permission by code", description = "Retrieves permission details by its code")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Permission found"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Permission not found"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @GetMapping("/code/{code}")
    @PreAuthorize("hasAuthority('PERMISSION_READ')")
    public ResponseEntity<ApiResponse<PermissionDto>> getPermissionByCode(
            @Parameter(description = "Permission code") @PathVariable String code) {
        
        log.info("Fetching permission with code: {}", code);
        ApiResponse<PermissionDto> response = permissionService.getPermissionByCode(code);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get all permissions", description = "Retrieves a list of all permissions")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Permissions retrieved successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @GetMapping
    @PreAuthorize("hasAuthority('PERMISSION_READ')")
    public ResponseEntity<ApiResponse<List<PermissionDto>>> getAllPermissions() {
        
        log.info("Fetching all permissions");
        ApiResponse<List<PermissionDto>> response = permissionService.getAllPermissions();
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Search permissions by code", description = "Searches permissions by code")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Permissions searched successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @GetMapping("/search/code")
    @PreAuthorize("hasAuthority('PERMISSION_READ')")
    public ResponseEntity<ApiResponse<List<PermissionDto>>> searchPermissionsByCode(
            @Parameter(description = "Search keyword") @RequestParam String keyword) {
        
        log.info("Searching permissions with code keyword: {}", keyword);
        ApiResponse<List<PermissionDto>> response = permissionService.searchPermissionsByCode(keyword);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Search permissions by description", description = "Searches permissions by description")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Permissions searched successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @GetMapping("/search/description")
    @PreAuthorize("hasAuthority('PERMISSION_READ')")
    public ResponseEntity<ApiResponse<List<PermissionDto>>> searchPermissionsByDescription(
            @Parameter(description = "Search keyword") @RequestParam String keyword) {
        
        log.info("Searching permissions with description keyword: {}", keyword);
        ApiResponse<List<PermissionDto>> response = permissionService.searchPermissionsByDescription(keyword);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Update permission", description = "Updates an existing permission")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Permission updated successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid input"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Permission not found"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "409", description = "Permission already exists"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('PERMISSION_UPDATE')")
    public ResponseEntity<ApiResponse<PermissionDto>> updatePermission(
            @Parameter(description = "Permission ID") @PathVariable Long id,
            @Parameter(description = "Permission code") @RequestParam String code,
            @Parameter(description = "Permission description") @RequestParam(required = false) String description,
            @RequestHeader(value = "X-User-Id", defaultValue = "system") String userId) {
        
        log.info("Updating permission with ID: {}", id);
        ApiResponse<PermissionDto> response = permissionService.updatePermission(id, code, description, userId);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Delete permission", description = "Deletes a permission by its ID")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Permission deleted successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Permission not found"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "409", description = "Permission is assigned to roles"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('PERMISSION_DELETE')")
    public ResponseEntity<ApiResponse<Void>> deletePermission(
            @Parameter(description = "Permission ID") @PathVariable Long id) {
        
        log.info("Deleting permission with ID: {}", id);
        ApiResponse<Void> response = permissionService.deletePermission(id);
        return ResponseEntity.ok(response);
    }
}
