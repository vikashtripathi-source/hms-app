package com.hms.it.service;

import com.hms.common.dto.ApiResponse;
import com.hms.common.exception.AuthorizationException;
import com.hms.common.exception.ResourceNotFoundException;
import com.hms.it.dto.AccessGroupDto;
import com.hms.it.dto.RoleDto;
import com.hms.it.entity.AccessGroup;
import com.hms.it.entity.Role;
import com.hms.it.repository.AccessGroupRepository;
import com.hms.it.repository.RoleRepository;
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
public class AccessGroupService {

    private final AccessGroupRepository accessGroupRepository;
    private final RoleRepository roleRepository;

    public ApiResponse<AccessGroupDto> createAccessGroup(String name, String description, Set<Long> roleIds, String createdBy) {
        log.info("Creating new access group: {}", name);

        if (accessGroupRepository.existsByName(name)) {
            throw new AuthorizationException(AuthorizationException.ACCESS_GROUP_NOT_FOUND, "Access group with this name already exists", "Access group already exists: " + name, name);
        }

        AccessGroup accessGroup = AccessGroup.builder()
                .name(name)
                .description(description)
                .createdBy(createdBy)
                .createdOn(LocalDateTime.now())
                .build();

        // Set roles
        if (roleIds != null && !roleIds.isEmpty()) {
            Set<Role> roles = new HashSet<>(roleRepository.findAllById(roleIds));
            accessGroup.setRoles(roles);
        }

        AccessGroup savedAccessGroup = accessGroupRepository.save(accessGroup);
        AccessGroupDto accessGroupDto = mapToAccessGroupDto(savedAccessGroup);

        log.info("Access group created successfully with ID: {}", savedAccessGroup.getId());
        return ApiResponse.success(accessGroupDto, "Access group created successfully");
    }

    public ApiResponse<AccessGroupDto> getAccessGroupById(Long id) {
        log.info("Fetching access group with ID: {}", id);

        AccessGroup accessGroup = accessGroupRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("AccessGroup", "id", id));

        AccessGroupDto accessGroupDto = mapToAccessGroupDto(accessGroup);
        return ApiResponse.success(accessGroupDto, "Access group fetched successfully");
    }

    public ApiResponse<AccessGroupDto> getAccessGroupByName(String name) {
        log.info("Fetching access group with name: {}", name);

        AccessGroup accessGroup = accessGroupRepository.findByName(name)
                .orElseThrow(() -> new ResourceNotFoundException("AccessGroup", "name", name));

        AccessGroupDto accessGroupDto = mapToAccessGroupDto(accessGroup);
        return ApiResponse.success(accessGroupDto, "Access group fetched successfully");
    }

    public ApiResponse<List<AccessGroupDto>> getAllAccessGroups() {
        log.info("Fetching all access groups");

        List<AccessGroup> accessGroups = accessGroupRepository.findAll();
        List<AccessGroupDto> accessGroupDtos = accessGroups.stream()
                .map(this::mapToAccessGroupDto)
                .collect(Collectors.toList());

        return ApiResponse.success(accessGroupDtos, "Access groups fetched successfully");
    }

    public ApiResponse<List<AccessGroupDto>> searchAccessGroups(String keyword) {
        log.info("Searching access groups with keyword: {}", keyword);

        List<AccessGroup> accessGroups = accessGroupRepository.findByNameContaining(keyword);
        List<AccessGroupDto> accessGroupDtos = accessGroups.stream()
                .map(this::mapToAccessGroupDto)
                .collect(Collectors.toList());

        return ApiResponse.success(accessGroupDtos, "Access groups searched successfully");
    }

    public ApiResponse<AccessGroupDto> updateAccessGroup(Long id, String name, String description, Set<Long> roleIds, String modifiedBy) {
        log.info("Updating access group with ID: {}", id);

        AccessGroup existingAccessGroup = accessGroupRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("AccessGroup", "id", id));

        if (!existingAccessGroup.getName().equals(name) && accessGroupRepository.existsByName(name)) {
            throw new AuthorizationException(AuthorizationException.ACCESS_GROUP_NOT_FOUND, "Access group with this name already exists", "Access group already exists: " + name, name);
        }

        existingAccessGroup.setName(name);
        existingAccessGroup.setDescription(description);
        existingAccessGroup.setUpdatedBy(modifiedBy);
        existingAccessGroup.setUpdatedOn(LocalDateTime.now());

        // Update roles
        if (roleIds != null) {
            Set<Role> roles = new HashSet<>(roleRepository.findAllById(roleIds));
            existingAccessGroup.setRoles(roles);
        }

        AccessGroup updatedAccessGroup = accessGroupRepository.save(existingAccessGroup);
        AccessGroupDto accessGroupDto = mapToAccessGroupDto(updatedAccessGroup);

        log.info("Access group updated successfully with ID: {}", updatedAccessGroup.getId());
        return ApiResponse.success(accessGroupDto, "Access group updated successfully");
    }

    public ApiResponse<Void> deleteAccessGroup(Long id) {
        log.info("Deleting access group with ID: {}", id);

        AccessGroup accessGroup = accessGroupRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("AccessGroup", "id", id));

        // Check if access group has users
        if (!accessGroup.getUsers().isEmpty()) {
            throw AuthorizationException.invalidRoleAssignment(accessGroup.getName(), "Access group is assigned to users");
        }

        accessGroupRepository.delete(accessGroup);

        log.info("Access group deleted successfully with ID: {}", id);
        return ApiResponse.success(null, "Access group deleted successfully");
    }

    private AccessGroupDto mapToAccessGroupDto(AccessGroup accessGroup) {
        return AccessGroupDto.builder()
                .id(accessGroup.getId())
                .name(accessGroup.getName())
                .description(accessGroup.getDescription())
                .roles(accessGroup.getRoles().stream()
                        .map(this::mapToRoleDto)
                        .collect(Collectors.toSet()))
                .createdBy(accessGroup.getCreatedBy())
                .createdOn(accessGroup.getCreatedOn())
                .modifiedBy(accessGroup.getUpdatedBy())
                .modifiedOn(accessGroup.getUpdatedOn())
                .build();
    }

    private RoleDto mapToRoleDto(Role role) {
        return RoleDto.builder()
                .id(role.getId())
                .name(role.getName())
                .description(role.getDescription())
                .createdBy(role.getCreatedBy())
                .createdOn(role.getCreatedOn())
                .modifiedBy(role.getUpdatedBy())
                .modifiedOn(role.getUpdatedOn())
                .build();
    }
}
