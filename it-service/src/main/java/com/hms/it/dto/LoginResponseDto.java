package com.hms.it.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Set;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Login Response DTO for authentication response")
public class LoginResponseDto {

    @Schema(description = "JWT access token", example = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...")
    private String accessToken;

    @Schema(description = "Token type", example = "Bearer")
    private String tokenType;

    @Schema(description = "Token expiration time", example = "2023-01-02T10:00:00")
    private LocalDateTime expiresAt;

    @Schema(description = "User information")
    private UserDto user;

    @Schema(description = "User permissions", example = "[\"USER_READ\", \"USER_WRITE\", \"ROLE_READ\"]")
    private Set<String> permissions;

    @Schema(description = "User roles", example = "[\"DOCTOR\", \"USER\"]")
    private Set<String> userRoles;
}
