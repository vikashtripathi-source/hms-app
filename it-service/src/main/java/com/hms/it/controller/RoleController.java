package com.hms.it.controller;

import com.hms.common.dto.ApiResponse;
import com.hms.it.dto.RoleDto;
import com.hms.it.service.RoleService;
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
import java.util.Set;

@RestController
@RequestMapping("/api/v1/roles")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Role Management", description = "APIs for managing user roles and permissions")
@SecurityRequirement(name = "Bearer Authentication")
public class RoleController {

    private final RoleService roleService;

    @Operation(summary = "Create a new role", description = "Creates a new role with specified permissions")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "201", description = "Role created successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid input"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "409", description = "Role already exists"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @PostMapping
    @PreAuthorize("hasAuthority('ROLE_CREATE')")
    public ResponseEntity<ApiResponse<RoleDto>> createRole(
            @Parameter(description = "Role name") @RequestParam String name,
            @Parameter(description = "Role description") @RequestParam(required = false) String description,
            @Parameter(description = "Permission IDs") @RequestParam(required = false) Set<Long> permissionIds,
            @RequestHeader(value = "X-User-Id", defaultValue = "system") String userId) {
        
        log.info("Creating new role: {}", name);
        ApiResponse<RoleDto> response = roleService.createRole(name, description, permissionIds, userId);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @Operation(summary = "Get role by ID", description = "Retrieves role details by its ID")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Role found"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Role not found"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_READ')")
    public ResponseEntity<ApiResponse<RoleDto>> getRoleById(
            @Parameter(description = "Role ID") @PathVariable Long id) {
        
        log.info("Fetching role with ID: {}", id);
        ApiResponse<RoleDto> response = roleService.getRoleById(id);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get role by name", description = "Retrieves role details by its name")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Role found"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Role not found"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @GetMapping("/name/{name}")
    @PreAuthorize("hasAuthority('ROLE_READ')")
    public ResponseEntity<ApiResponse<RoleDto>> getRoleByName(
            @Parameter(description = "Role name") @PathVariable String name) {
        
        log.info("Fetching role with name: {}", name);
        ApiResponse<RoleDto> response = roleService.getRoleByName(name);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get all roles", description = "Retrieves a list of all roles")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Roles retrieved successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @GetMapping
    @PreAuthorize("hasAuthority('ROLE_READ')")
    public ResponseEntity<ApiResponse<List<RoleDto>>> getAllRoles() {
        
        log.info("Fetching all roles");
        ApiResponse<List<RoleDto>> response = roleService.getAllRoles();
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Search roles", description = "Searches roles by name")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Roles searched successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @GetMapping("/search")
    @PreAuthorize("hasAuthority('ROLE_READ')")
    public ResponseEntity<ApiResponse<List<RoleDto>>> searchRoles(
            @Parameter(description = "Search keyword") @RequestParam String keyword) {
        
        log.info("Searching roles with keyword: {}", keyword);
        ApiResponse<List<RoleDto>> response = roleService.searchRoles(keyword);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Update role", description = "Updates an existing role")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Role updated successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid input"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Role not found"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "409", description = "Role already exists"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_UPDATE')")
    public ResponseEntity<ApiResponse<RoleDto>> updateRole(
            @Parameter(description = "Role ID") @PathVariable Long id,
            @Parameter(description = "Role name") @RequestParam String name,
            @Parameter(description = "Role description") @RequestParam(required = false) String description,
            @Parameter(description = "Permission IDs") @RequestParam(required = false) Set<Long> permissionIds,
            @RequestHeader(value = "X-User-Id", defaultValue = "system") String userId) {
        
        log.info("Updating role with ID: {}", id);
        ApiResponse<RoleDto> response = roleService.updateRole(id, name, description, permissionIds, userId);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Delete role", description = "Deletes a role by its ID")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Role deleted successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Role not found"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "409", description = "Role is assigned to users"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_DELETE')")
    public ResponseEntity<ApiResponse<Void>> deleteRole(
            @Parameter(description = "Role ID") @PathVariable Long id) {
        
        log.info("Deleting role with ID: {}", id);
        ApiResponse<Void> response = roleService.deleteRole(id);
        return ResponseEntity.ok(response);
    }
}
