package com.hms.it.service;

import com.hms.common.dto.ApiResponse;
import com.hms.common.exception.AuthorizationException;
import com.hms.common.exception.ResourceNotFoundException;
import com.hms.it.dto.RoleDto;
import com.hms.it.dto.PermissionDto;
import com.hms.it.entity.Role;
import com.hms.it.entity.Permission;
import com.hms.it.repository.RoleRepository;
import com.hms.it.repository.PermissionRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class RoleService {

    private final RoleRepository roleRepository;
    private final PermissionRepository permissionRepository;

    public ApiResponse<RoleDto> createRole(String name, String description, Set<Long> permissionIds, String createdBy) {
        log.info("Creating new role: {}", name);

        if (roleRepository.existsByName(name)) {
            throw AuthorizationException.roleAlreadyExists(name);
        }

        Role role = Role.builder()
                .name(name)
                .description(description)
                .createdBy(createdBy)
                .createdOn(LocalDateTime.now())
                .build();

        // Set permissions
        if (permissionIds != null && !permissionIds.isEmpty()) {
            Set<Permission> permissions = new HashSet<>(permissionRepository.findAllById(permissionIds));
            role.setPermissions(permissions);
        }

        Role savedRole = roleRepository.save(role);
        RoleDto roleDto = mapToRoleDto(savedRole);

        log.info("Role created successfully with ID: {}", savedRole.getId());
        return ApiResponse.success(roleDto, "Role created successfully");
    }

    public ApiResponse<RoleDto> getRoleById(Long id) {
        log.info("Fetching role with ID: {}", id);

        Role role = roleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Role", "id", id));

        RoleDto roleDto = mapToRoleDto(role);
        return ApiResponse.success(roleDto, "Role fetched successfully");
    }

    public ApiResponse<RoleDto> getRoleByName(String name) {
        log.info("Fetching role with name: {}", name);

        Role role = roleRepository.findByName(name)
                .orElseThrow(() -> new ResourceNotFoundException("Role", "name", name));

        RoleDto roleDto = mapToRoleDto(role);
        return ApiResponse.success(roleDto, "Role fetched successfully");
    }

    public ApiResponse<List<RoleDto>> getAllRoles() {
        log.info("Fetching all roles");

        List<Role> roles = roleRepository.findAll();
        List<RoleDto> roleDtos = roles.stream()
                .map(this::mapToRoleDto)
                .collect(Collectors.toList());

        return ApiResponse.success(roleDtos, "Roles fetched successfully");
    }

    public ApiResponse<List<RoleDto>> searchRoles(String keyword) {
        log.info("Searching roles with keyword: {}", keyword);

        List<Role> roles = roleRepository.findByNameContaining(keyword);
        List<RoleDto> roleDtos = roles.stream()
                .map(this::mapToRoleDto)
                .collect(Collectors.toList());

        return ApiResponse.success(roleDtos, "Roles searched successfully");
    }

    public ApiResponse<RoleDto> updateRole(Long id, String name, String description, Set<Long> permissionIds, String modifiedBy) {
        log.info("Updating role with ID: {}", id);

        Role existingRole = roleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Role", "id", id));

        if (!existingRole.getName().equals(name) && roleRepository.existsByName(name)) {
            throw AuthorizationException.roleAlreadyExists(name);
        }

        existingRole.setName(name);
        existingRole.setDescription(description);
        existingRole.setUpdatedBy(modifiedBy);
        existingRole.setUpdatedOn(LocalDateTime.now());

        // Update permissions
        if (permissionIds != null) {
            Set<Permission> permissions = new HashSet<>(permissionRepository.findAllById(permissionIds));
            existingRole.setPermissions(permissions);
        }

        Role updatedRole = roleRepository.save(existingRole);
        RoleDto roleDto = mapToRoleDto(updatedRole);

        log.info("Role updated successfully with ID: {}", updatedRole.getId());
        return ApiResponse.success(roleDto, "Role updated successfully");
    }

    public ApiResponse<Void> deleteRole(Long id) {
        log.info("Deleting role with ID: {}", id);

        Role role = roleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Role", "id", id));

        // Check if role has users
        if (!role.getUsers().isEmpty()) {
            throw AuthorizationException.invalidRoleAssignment(role.getName(), "Role is assigned to users");
        }

        roleRepository.delete(role);

        log.info("Role deleted successfully with ID: {}", id);
        return ApiResponse.success(null, "Role deleted successfully");
    }

    private RoleDto mapToRoleDto(Role role) {
        return RoleDto.builder()
                .id(role.getId())
                .name(role.getName())
                .description(role.getDescription())
                .permissions(role.getPermissions().stream()
                        .map(this::mapToPermissionDto)
                        .collect(Collectors.toSet()))
                .createdBy(role.getCreatedBy())
                .createdOn(role.getCreatedOn())
                .modifiedBy(role.getUpdatedBy())
                .modifiedOn(role.getUpdatedOn())
                .build();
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
