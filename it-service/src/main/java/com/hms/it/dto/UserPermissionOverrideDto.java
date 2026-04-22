package com.hms.it.dto;

import com.hms.it.entity.UserPermissionOverride;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "User Permission Override DTO")
public class UserPermissionOverrideDto {

    private Long id;

    @Schema(description = "User ID", example = "1")
    private Long userId;

    @Schema(description = "Permission ID", example = "1")
    private Long permissionId;

    @Schema(description = "Grant type", example = "GRANT")
    private UserPermissionOverride.GrantType grantType;

    @Schema(description = "Created by", example = "admin")
    private String createdBy;

    @Schema(description = "Created on", example = "2023-01-01T10:00:00")
    private LocalDateTime createdOn;

    @Schema(description = "Modified by", example = "admin")
    private String modifiedBy;

    @Schema(description = "Modified on", example = "2023-01-02T10:00:00")
    private LocalDateTime modifiedOn;
}
