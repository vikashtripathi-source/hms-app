package com.hms.it.controller;

import com.hms.common.dto.ApiResponse;
import com.hms.it.dto.*;
import com.hms.it.service.AuthenticationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Authentication Management", description = "APIs for user authentication and authorization management")
@SecurityRequirement(name = "Bearer Authentication")
public class AuthenticationController {

    private final AuthenticationService authenticationService;

    @Operation(summary = "User login", description = "Authenticate user and return JWT token")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Login successful"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "401", description = "Invalid credentials"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Account inactive")
    })
    @PostMapping("/login")
    public ResponseEntity<ApiResponse<LoginResponseDto>> login(
            @Valid @RequestBody LoginRequestDto loginRequest) {
        
        log.info("Login attempt for user: {}", loginRequest.getEmail());
        ApiResponse<LoginResponseDto> response = authenticationService.authenticate(loginRequest);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Create new user", description = "Create a new user with roles and permissions")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "201", description = "User created successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid input"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "409", description = "User already exists"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @PostMapping("/users")
    @PreAuthorize("hasAuthority('USER_CREATE')")
    public ResponseEntity<ApiResponse<UserDto>> createUser(
            @Valid @RequestBody UserCreateDto userCreateDto,
            @RequestHeader(value = "X-User-Id", defaultValue = "system") String userId) {
        
        log.info("Creating new user: {}", userCreateDto.getEmail());
        ApiResponse<UserDto> response = authenticationService.createUser(userCreateDto, userId);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @Operation(summary = "Get user by ID", description = "Retrieve user details by ID")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "User found"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "User not found"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @GetMapping("/users/{id}")
    @PreAuthorize("hasAuthority('USER_READ')")
    public ResponseEntity<ApiResponse<UserDto>> getUserById(
            @Parameter(description = "User ID") @PathVariable Long id) {
        
        log.info("Fetching user with ID: {}", id);
        ApiResponse<UserDto> response = authenticationService.getUserById(id);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get user by email", description = "Retrieve user details by email")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "User found"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "User not found"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @GetMapping("/users/email/{email}")
    @PreAuthorize("hasAuthority('USER_READ')")
    public ResponseEntity<ApiResponse<UserDto>> getUserByEmail(
            @Parameter(description = "User email") @PathVariable String email) {
        
        log.info("Fetching user with email: {}", email);
        ApiResponse<UserDto> response = authenticationService.getUserByEmail(email);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get all users", description = "Retrieve all users")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Users retrieved successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @GetMapping("/users")
    @PreAuthorize("hasAuthority('USER_READ')")
    public ResponseEntity<ApiResponse<List<UserDto>>> getAllUsers() {
        
        log.info("Fetching all users");
        ApiResponse<List<UserDto>> response = authenticationService.getAllUsers();
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get active users", description = "Retrieve only active users")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Active users retrieved successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @GetMapping("/users/active")
    @PreAuthorize("hasAuthority('USER_READ')")
    public ResponseEntity<ApiResponse<List<UserDto>>> getActiveUsers() {
        
        log.info("Fetching active users");
        ApiResponse<List<UserDto>> response = authenticationService.getActiveUsers();
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Search users", description = "Search users by email")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Users searched successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @GetMapping("/users/search")
    @PreAuthorize("hasAuthority('USER_READ')")
    public ResponseEntity<ApiResponse<List<UserDto>>> searchUsers(
            @Parameter(description = "Search keyword") @RequestParam String keyword) {
        
        log.info("Searching users with keyword: {}", keyword);
        ApiResponse<List<UserDto>> response = authenticationService.searchUsers(keyword);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Change password", description = "Change user password")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Password changed successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid input"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "401", description = "Current password incorrect"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "User not found")
    })
    @PutMapping("/users/{id}/change-password")
    @PreAuthorize("hasAuthority('USER_UPDATE') or (hasAuthority('SELF_PASSWORD_CHANGE') and @userService.isCurrentUser(#id))")
    public ResponseEntity<ApiResponse<Void>> changePassword(
            @Parameter(description = "User ID") @PathVariable Long id,
            @Valid @RequestBody PasswordChangeDto passwordChangeDto,
            @RequestHeader(value = "X-User-Id", defaultValue = "system") String userId) {
        
        log.info("Changing password for user ID: {}", id);
        ApiResponse<Void> response = authenticationService.changePassword(id, passwordChangeDto, userId);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Deactivate user", description = "Deactivate a user account")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "User deactivated successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "User not found")
    })
    @PatchMapping("/users/{id}/deactivate")
    @PreAuthorize("hasAuthority('USER_DEACTIVATE')")
    public ResponseEntity<ApiResponse<Void>> deactivateUser(
            @Parameter(description = "User ID") @PathVariable Long id,
            @RequestHeader(value = "X-User-Id", defaultValue = "system") String userId) {
        
        log.info("Deactivating user with ID: {}", id);
        ApiResponse<Void> response = authenticationService.deactivateUser(id, userId);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Activate user", description = "Activate a user account")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "User activated successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "User not found")
    })
    @PatchMapping("/users/{id}/activate")
    @PreAuthorize("hasAuthority('USER_ACTIVATE')")
    public ResponseEntity<ApiResponse<Void>> activateUser(
            @Parameter(description = "User ID") @PathVariable Long id,
            @RequestHeader(value = "X-User-Id", defaultValue = "system") String userId) {
        
        log.info("Activating user with ID: {}", id);
        ApiResponse<Void> response = authenticationService.activateUser(id, userId);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get current user profile", description = "Get current authenticated user profile")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Profile retrieved successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "401", description = "Not authenticated")
    })
    @GetMapping("/profile")
    public ResponseEntity<ApiResponse<UserDto> > getCurrentUserProfile() {
        
        // This would typically extract user ID from JWT token
        // For now, we'll implement a basic version
        log.info("Fetching current user profile");
        // Implementation would extract user from security context
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).build();
    }
}
