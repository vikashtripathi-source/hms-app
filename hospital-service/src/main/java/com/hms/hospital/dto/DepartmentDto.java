package com.hms.hospital.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Department DTO")
public class DepartmentDto {

    private Long id;

    @NotBlank(message = "Department name is required")
    @Size(max = 150, message = "Department name must not exceed 150 characters")
    @Schema(description = "Department name", example = "Cardiology", required = true)
    private String deptName;

    @NotBlank(message = "Department code is required")
    @Size(max = 20, message = "Department code must not exceed 20 characters")
    @Schema(description = "Department code", example = "CARD", required = true)
    private String deptCode;

    @Schema(description = "Created by", example = "admin")
    private String createdBy;

    @Schema(description = "Created on", example = "2023-01-01T10:00:00")
    private String createdOn;

    @Schema(description = "Modified by", example = "admin")
    private String modifiedBy;

    @Schema(description = "Modified on", example = "2023-01-02T10:00:00")
    private String modifiedOn;

    @Schema(description = "Active status", example = "true")
    private Boolean active;
}
