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
@Schema(description = "User DTO for user management")
public class UserDto {

    private Long id;

    @Schema(description = "User email address", example = "john.doe@hms.com")
    private String email;

    @Schema(description = "Account active status", example = "true")
    private Boolean active;

    @Schema(description = "User roles")
    private Set<RoleDto> roles;

    @Schema(description = "User access groups")
    private Set<AccessGroupDto> accessGroups;

    @Schema(description = "User permission overrides")
    private Set<UserPermissionOverrideDto> permissionOverrides;

    @Schema(description = "Created by", example = "admin")
    private String createdBy;

    @Schema(description = "Created on", example = "2023-01-01T10:00:00")
    private LocalDateTime createdOn;

    @Schema(description = "Modified by", example = "admin")
    private String modifiedBy;

    @Schema(description = "Modified on", example = "2023-01-02T10:00:00")
    private LocalDateTime modifiedOn;
}
