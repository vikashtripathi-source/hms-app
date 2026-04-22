package com.hms.it.service;

import com.hms.common.dto.ApiResponse;
import com.hms.common.exception.AuthenticationException;
import com.hms.common.exception.AuthorizationException;
import com.hms.common.exception.ValidationException;
import com.hms.common.exception.ResourceNotFoundException;
import com.hms.it.dto.*;
import com.hms.it.entity.*;
import com.hms.it.repository.*;
import com.hms.it.security.JwtService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class AuthenticationService {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PermissionRepository permissionRepository;
    private final AccessGroupRepository accessGroupRepository;
    private final UserPermissionOverrideRepository userPermissionOverrideRepository;
    private final PasswordEncoder passwordEncoder;

    public ApiResponse<LoginResponseDto> authenticate(LoginRequestDto loginRequest) {
        log.info("Authenticating user: {}", loginRequest.getEmail());

        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            loginRequest.getEmail(),
                            loginRequest.getPassword()
                    )
            );

            User user = userRepository.findByEmail(loginRequest.getEmail())
                    .orElseThrow(() -> AuthenticationException.userNotFound(loginRequest.getEmail()));

            if (!user.getActive()) {
                throw AuthenticationException.userInactive(loginRequest.getEmail());
            }

            Set<String> permissions = getUserPermissions(user.getId());
            Set<String> userRoles = getUserRoles(user.getId());

            Map<String, Object> claims = new HashMap<>();
            claims.put("userId", user.getId());
            claims.put("roles", userRoles);
            claims.put("permissions", permissions);

            String token = jwtService.generateToken(user.getEmail(), claims);
            LocalDateTime expiresAt = LocalDateTime.now().plusSeconds(jwtService.getJwtExpiration() / 1000);

            LoginResponseDto response = LoginResponseDto.builder()
                    .accessToken(token)
                    .tokenType("Bearer")
                    .expiresAt(expiresAt)
                    .user(mapToUserDto(user))
                    .permissions(permissions)
                    .userRoles(userRoles)
                    .build();

            log.info("User authenticated successfully: {}", loginRequest.getEmail());
            return ApiResponse.success(response, "Authentication successful");

        } catch (BadCredentialsException e) {
            log.warn("Authentication failed for user: {}", loginRequest.getEmail());
            throw AuthenticationException.invalidCredentials(loginRequest.getEmail());
        }
    }

    public ApiResponse<UserDto> createUser(UserCreateDto userCreateDto, String createdBy) {
        log.info("Creating new user: {}", userCreateDto.getEmail());

        if (userRepository.existsByEmail(userCreateDto.getEmail())) {
            throw ValidationException.duplicateValue("email", userCreateDto.getEmail());
        }

        User user = User.builder()
                .email(userCreateDto.getEmail())
                .password(passwordEncoder.encode(userCreateDto.getPassword()))
                .active(true)
                .createdBy(createdBy)
                .createdOn(LocalDateTime.now())
                .build();

        // Set roles
        if (userCreateDto.getRoleIds() != null && !userCreateDto.getRoleIds().isEmpty()) {
            Set<Role> roles = new HashSet<>(roleRepository.findAllById(userCreateDto.getRoleIds()));
            user.setRoles(roles);
        }

        // Set access groups
        if (userCreateDto.getAccessGroupIds() != null && !userCreateDto.getAccessGroupIds().isEmpty()) {
            Set<AccessGroup> accessGroups = new HashSet<>(accessGroupRepository.findAllById(userCreateDto.getAccessGroupIds()));
            user.setAccessGroups(accessGroups);
        }

        // Set permission overrides
        if (userCreateDto.getPermissionOverrides() != null && !userCreateDto.getPermissionOverrides().isEmpty()) {
            Set<UserPermissionOverride> overrides = userCreateDto.getPermissionOverrides().stream()
                    .map(overrideDto -> UserPermissionOverride.builder()
                            .permission(permissionRepository.findById(overrideDto.getPermissionId())
                                    .orElseThrow(() -> new ResourceNotFoundException("Permission not found")))
                            .grantType(overrideDto.getGrantType())
                            .createdBy(createdBy)
                            .createdOn(LocalDateTime.now())
                            .build())
                    .collect(Collectors.toSet());
            user.setPermissionOverrides(overrides);
        }

        User savedUser = userRepository.save(user);
        UserDto userDto = mapToUserDto(savedUser);

        log.info("User created successfully with ID: {}", savedUser.getId());
        return ApiResponse.success(userDto, "User created successfully");
    }

    public ApiResponse<UserDto> getUserById(Long id) {
        log.info("Fetching user with ID: {}", id);

        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with ID: " + id));

        UserDto userDto = mapToUserDto(user);
        return ApiResponse.success(userDto, "User fetched successfully");
    }

    public ApiResponse<UserDto> getUserByEmail(String email) {
        log.info("Fetching user with email: {}", email);

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with email: " + email));

        UserDto userDto = mapToUserDto(user);
        return ApiResponse.success(userDto, "User fetched successfully");
    }

    public ApiResponse<List<UserDto>> getAllUsers() {
        log.info("Fetching all users");

        List<User> users = userRepository.findAll();
        List<UserDto> userDtos = users.stream()
                .map(this::mapToUserDto)
                .collect(Collectors.toList());

        return ApiResponse.success(userDtos, "Users fetched successfully");
    }

    public ApiResponse<List<UserDto>> getActiveUsers() {
        log.info("Fetching active users");

        List<User> users = userRepository.findActiveUsers();
        List<UserDto> userDtos = users.stream()
                .map(this::mapToUserDto)
                .collect(Collectors.toList());

        return ApiResponse.success(userDtos, "Active users fetched successfully");
    }

    public ApiResponse<List<UserDto>> searchUsers(String keyword) {
        log.info("Searching users with keyword: {}", keyword);

        List<User> users = userRepository.findByEmailContaining(keyword);
        List<UserDto> userDtos = users.stream()
                .map(this::mapToUserDto)
                .collect(Collectors.toList());

        return ApiResponse.success(userDtos, "Users searched successfully");
    }

    public ApiResponse<Void> changePassword(Long userId, PasswordChangeDto passwordChangeDto, String modifiedBy) {
        log.info("Changing password for user ID: {}", userId);

        if (!passwordChangeDto.getNewPassword().equals(passwordChangeDto.getConfirmPassword())) {
            throw ValidationException.passwordMismatch();
        }

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", userId));

        if (!passwordEncoder.matches(passwordChangeDto.getCurrentPassword(), user.getPassword())) {
            throw AuthenticationException.invalidCredentials("Password change attempt for user: " + userId);
        }

        user.setPassword(passwordEncoder.encode(passwordChangeDto.getNewPassword()));
        user.setModifiedBy(modifiedBy);
        user.setModifiedOn(LocalDateTime.now());

        userRepository.save(user);

        log.info("Password changed successfully for user ID: {}", userId);
        return ApiResponse.success(null, "Password changed successfully");
    }

    public ApiResponse<Void> deactivateUser(Long id, String modifiedBy) {
        log.info("Deactivating user with ID: {}", id);

        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with ID: " + id));

        user.setActive(false);
        user.setModifiedBy(modifiedBy);
        user.setModifiedOn(LocalDateTime.now());

        userRepository.save(user);

        log.info("User deactivated successfully with ID: {}", id);
        return ApiResponse.success(null, "User deactivated successfully");
    }

    public ApiResponse<Void> activateUser(Long id, String modifiedBy) {
        log.info("Activating user with ID: {}", id);

        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with ID: " + id));

        user.setActive(true);
        user.setModifiedBy(modifiedBy);
        user.setModifiedOn(LocalDateTime.now());

        userRepository.save(user);

        log.info("User activated successfully with ID: {}", id);
        return ApiResponse.success(null, "User activated successfully");
    }

    private Set<String> getUserPermissions(Long userId) {
        return userRepository.getUserPermissions(userId);
    }

    private Set<String> getUserRoles(Long userId) {
        return userRepository.getUserRoles(userId);
    }

    private UserDto mapToUserDto(User user) {
        return UserDto.builder()
                .id(user.getId())
                .email(user.getEmail())
                .active(user.getActive())
                .roles(user.getRoles().stream()
                        .map(this::mapToRoleDto)
                        .collect(Collectors.toSet()))
                .accessGroups(user.getAccessGroups().stream()
                        .map(this::mapToAccessGroupDto)
                        .collect(Collectors.toSet()))
                .permissionOverrides(user.getPermissionOverrides().stream()
                        .map(this::mapToUserPermissionOverrideDto)
                        .collect(Collectors.toSet()))
                .createdBy(user.getCreatedBy())
                .createdOn(user.getCreatedOn())
                .modifiedBy(user.getModifiedBy())
                .modifiedOn(user.getModifiedOn())
                .build();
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

    private UserPermissionOverrideDto mapToUserPermissionOverrideDto(UserPermissionOverride override) {
        return UserPermissionOverrideDto.builder()
                .id(override.getId())
                .userId(override.getUser().getId())
                .permissionId(override.getPermission().getId())
                .grantType(override.getGrantType())
                .createdBy(override.getCreatedBy())
                .createdOn(override.getCreatedOn())
                .modifiedBy(override.getUpdatedBy())
                .modifiedOn(override.getUpdatedOn())
                .build();
    }
}
