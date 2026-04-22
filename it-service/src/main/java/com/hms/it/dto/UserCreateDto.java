package com.hms.it.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "User Create DTO for creating new users")
public class UserCreateDto {

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    @Schema(description = "User email address", example = "john.doe@hms.com", required = true)
    private String email;

    @NotBlank(message = "Password is required")
    @Size(min = 8, max = 100, message = "Password must be between 8 and 100 characters")
    @Schema(description = "User password", example = "SecurePassword123!", required = true)
    private String password;

    @Schema(description = "User role IDs", example = "[1, 2]")
    private Set<Long> roleIds;

    @Schema(description = "User access group IDs", example = "[1, 2]")
    private Set<Long> accessGroupIds;

    @Schema(description = "User permission overrides", example = "[{permissionId: 1, grantType: 'GRANT'}]")
    private Set<UserPermissionOverrideCreateDto> permissionOverrides;
}
