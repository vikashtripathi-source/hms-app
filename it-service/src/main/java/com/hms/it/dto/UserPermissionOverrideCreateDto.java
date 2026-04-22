package com.hms.it.dto;

import com.hms.it.entity.UserPermissionOverride;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "User Permission Override Create DTO")
public class UserPermissionOverrideCreateDto {

    @Schema(description = "Permission ID", example = "1", required = true)
    private Long permissionId;

    @Schema(description = "Grant type", example = "GRANT", required = true)
    private UserPermissionOverride.GrantType grantType;
}
