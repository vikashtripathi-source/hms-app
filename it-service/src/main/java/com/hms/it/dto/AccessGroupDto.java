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
@Schema(description = "Access Group DTO for access group management")
public class AccessGroupDto {

    private Long id;

    @Schema(description = "Access group name", example = "DOCTORS")
    private String name;

    @Schema(description = "Access group description", example = "All medical doctors")
    private String description;

    @Schema(description = "Roles in this access group")
    private Set<RoleDto> roles;

    @Schema(description = "Created by", example = "admin")
    private String createdBy;

    @Schema(description = "Created on", example = "2023-01-01T10:00:00")
    private LocalDateTime createdOn;

    @Schema(description = "Modified by", example = "admin")
    private String modifiedBy;

    @Schema(description = "Modified on", example = "2023-01-02T10:00:00")
    private LocalDateTime modifiedOn;
}
