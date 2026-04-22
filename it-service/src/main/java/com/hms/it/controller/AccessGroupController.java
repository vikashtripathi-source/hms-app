package com.hms.it.controller;

import com.hms.common.dto.ApiResponse;
import com.hms.it.dto.AccessGroupDto;
import com.hms.it.service.AccessGroupService;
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
@RequestMapping("/api/v1/access-groups")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Access Group Management", description = "APIs for managing user access groups")
@SecurityRequirement(name = "Bearer Authentication")
public class AccessGroupController {

    private final AccessGroupService accessGroupService;

    @Operation(summary = "Create a new access group", description = "Creates a new access group with specified roles")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "201", description = "Access group created successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid input"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "409", description = "Access group already exists"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @PostMapping
    @PreAuthorize("hasAuthority('ACCESS_GROUP_CREATE')")
    public ResponseEntity<ApiResponse<AccessGroupDto>> createAccessGroup(
            @Parameter(description = "Access group name") @RequestParam String name,
            @Parameter(description = "Access group description") @RequestParam(required = false) String description,
            @Parameter(description = "Role IDs") @RequestParam(required = false) Set<Long> roleIds,
            @RequestHeader(value = "X-User-Id", defaultValue = "system") String userId) {
        
        log.info("Creating new access group: {}", name);
        ApiResponse<AccessGroupDto> response = accessGroupService.createAccessGroup(name, description, roleIds, userId);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @Operation(summary = "Get access group by ID", description = "Retrieves access group details by its ID")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Access group found"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Access group not found"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('ACCESS_GROUP_READ')")
    public ResponseEntity<ApiResponse<AccessGroupDto>> getAccessGroupById(
            @Parameter(description = "Access group ID") @PathVariable Long id) {
        
        log.info("Fetching access group with ID: {}", id);
        ApiResponse<AccessGroupDto> response = accessGroupService.getAccessGroupById(id);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get access group by name", description = "Retrieves access group details by its name")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Access group found"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Access group not found"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @GetMapping("/name/{name}")
    @PreAuthorize("hasAuthority('ACCESS_GROUP_READ')")
    public ResponseEntity<ApiResponse<AccessGroupDto>> getAccessGroupByName(
            @Parameter(description = "Access group name") @PathVariable String name) {
        
        log.info("Fetching access group with name: {}", name);
        ApiResponse<AccessGroupDto> response = accessGroupService.getAccessGroupByName(name);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get all access groups", description = "Retrieves a list of all access groups")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Access groups retrieved successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @GetMapping
    @PreAuthorize("hasAuthority('ACCESS_GROUP_READ')")
    public ResponseEntity<ApiResponse<List<AccessGroupDto>>> getAllAccessGroups() {
        
        log.info("Fetching all access groups");
        ApiResponse<List<AccessGroupDto>> response = accessGroupService.getAllAccessGroups();
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Search access groups", description = "Searches access groups by name")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Access groups searched successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @GetMapping("/search")
    @PreAuthorize("hasAuthority('ACCESS_GROUP_READ')")
    public ResponseEntity<ApiResponse<List<AccessGroupDto>>> searchAccessGroups(
            @Parameter(description = "Search keyword") @RequestParam String keyword) {
        
        log.info("Searching access groups with keyword: {}", keyword);
        ApiResponse<List<AccessGroupDto>> response = accessGroupService.searchAccessGroups(keyword);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Update access group", description = "Updates an existing access group")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Access group updated successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid input"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Access group not found"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "409", description = "Access group already exists"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('ACCESS_GROUP_UPDATE')")
    public ResponseEntity<ApiResponse<AccessGroupDto>> updateAccessGroup(
            @Parameter(description = "Access group ID") @PathVariable Long id,
            @Parameter(description = "Access group name") @RequestParam String name,
            @Parameter(description = "Access group description") @RequestParam(required = false) String description,
            @Parameter(description = "Role IDs") @RequestParam(required = false) Set<Long> roleIds,
            @RequestHeader(value = "X-User-Id", defaultValue = "system") String userId) {
        
        log.info("Updating access group with ID: {}", id);
        ApiResponse<AccessGroupDto> response = accessGroupService.updateAccessGroup(id, name, description, roleIds, userId);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Delete access group", description = "Deletes an access group by its ID")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Access group deleted successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Access group not found"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "409", description = "Access group is assigned to users"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('ACCESS_GROUP_DELETE')")
    public ResponseEntity<ApiResponse<Void>> deleteAccessGroup(
            @Parameter(description = "Access group ID") @PathVariable Long id) {
        
        log.info("Deleting access group with ID: {}", id);
        ApiResponse<Void> response = accessGroupService.deleteAccessGroup(id);
        return ResponseEntity.ok(response);
    }
}
