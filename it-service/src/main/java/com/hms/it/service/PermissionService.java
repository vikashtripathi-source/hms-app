package com.hms.it.service;

import com.hms.common.dto.ApiResponse;
import com.hms.common.exception.AuthorizationException;
import com.hms.common.exception.ResourceNotFoundException;
import com.hms.it.dto.PermissionDto;
import com.hms.it.entity.Permission;
import com.hms.it.repository.PermissionRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class PermissionService {

    private final PermissionRepository permissionRepository;

    public ApiResponse<PermissionDto> createPermission(String code, String description, String createdBy) {
        log.info("Creating new permission: {}", code);

        if (permissionRepository.existsByCode(code)) {
            throw AuthorizationException.permissionAlreadyExists(code);
        }

        Permission permission = Permission.builder()
                .code(code)
                .description(description)
                .createdBy(createdBy)
                .createdOn(LocalDateTime.now())
                .build();

        Permission savedPermission = permissionRepository.save(permission);
        PermissionDto permissionDto = mapToPermissionDto(savedPermission);

        log.info("Permission created successfully with ID: {}", savedPermission.getId());
        return ApiResponse.success(permissionDto, "Permission created successfully");
    }

    public ApiResponse<PermissionDto> getPermissionById(Long id) {
        log.info("Fetching permission with ID: {}", id);

        Permission permission = permissionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Permission", "id", id));

        PermissionDto permissionDto = mapToPermissionDto(permission);
        return ApiResponse.success(permissionDto, "Permission fetched successfully");
    }

    public ApiResponse<PermissionDto> getPermissionByCode(String code) {
        log.info("Fetching permission with code: {}", code);

        Permission permission = permissionRepository.findByCode(code)
                .orElseThrow(() -> new ResourceNotFoundException("Permission", "code", code));

        PermissionDto permissionDto = mapToPermissionDto(permission);
        return ApiResponse.success(permissionDto, "Permission fetched successfully");
    }

    public ApiResponse<List<PermissionDto>> getAllPermissions() {
        log.info("Fetching all permissions");

        List<Permission> permissions = permissionRepository.findAll();
        List<PermissionDto> permissionDtos = permissions.stream()
                .map(this::mapToPermissionDto)
                .collect(Collectors.toList());

        return ApiResponse.success(permissionDtos, "Permissions fetched successfully");
    }

    public ApiResponse<List<PermissionDto>> searchPermissionsByCode(String keyword) {
        log.info("Searching permissions with code keyword: {}", keyword);

        List<Permission> permissions = permissionRepository.findByCodeContaining(keyword);
        List<PermissionDto> permissionDtos = permissions.stream()
                .map(this::mapToPermissionDto)
                .collect(Collectors.toList());

        return ApiResponse.success(permissionDtos, "Permissions searched successfully");
    }

    public ApiResponse<List<PermissionDto>> searchPermissionsByDescription(String keyword) {
        log.info("Searching permissions with description keyword: {}", keyword);

        List<Permission> permissions = permissionRepository.findByDescriptionContaining(keyword);
        List<PermissionDto> permissionDtos = permissions.stream()
                .map(this::mapToPermissionDto)
                .collect(Collectors.toList());

        return ApiResponse.success(permissionDtos, "Permissions searched successfully");
    }

    public ApiResponse<PermissionDto> updatePermission(Long id, String code, String description, String modifiedBy) {
        log.info("Updating permission with ID: {}", id);

        Permission existingPermission = permissionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Permission", "id", id));

        if (!existingPermission.getCode().equals(code) && permissionRepository.existsByCode(code)) {
            throw AuthorizationException.permissionAlreadyExists(code);
        }

        existingPermission.setCode(code);
        existingPermission.setDescription(description);
        existingPermission.setUpdatedBy(modifiedBy);
        existingPermission.setUpdatedOn(LocalDateTime.now());

        Permission updatedPermission = permissionRepository.save(existingPermission);
        PermissionDto permissionDto = mapToPermissionDto(updatedPermission);

        log.info("Permission updated successfully with ID: {}", updatedPermission.getId());
        return ApiResponse.success(permissionDto, "Permission updated successfully");
    }

    public ApiResponse<Void> deletePermission(Long id) {
        log.info("Deleting permission with ID: {}", id);

        Permission permission = permissionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Permission", "id", id));

        // Check if permission is assigned to roles
        if (!permission.getRoles().isEmpty()) {
            throw AuthorizationException.invalidRoleAssignment("Permission", "Permission is assigned to roles");
        }

        permissionRepository.delete(permission);

        log.info("Permission deleted successfully with ID: {}", id);
        return ApiResponse.success(null, "Permission deleted successfully");
    }

    private PermissionDto mapToPermissionDto(Permission permission) {
        return PermissionDto.builder()
                .id(permission.getId())
                .code(permission.getCode())
                .description(permission.getDescription())
                .createdBy(permission.getCreatedBy())
                .createdOn(permission.getCreatedOn())
                .modifiedBy(permission.getUpdatedBy())
                .modifiedOn(permission.getUpdatedOn())
                .build();
    }
}
