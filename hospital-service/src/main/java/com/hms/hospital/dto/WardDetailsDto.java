package com.hms.hospital.dto;

import com.hms.hospital.entity.WardDetails;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Ward Details DTO")
public class WardDetailsDto {

    private Long id;

    @NotBlank(message = "Ward number is required")
    @Size(max = 20, message = "Ward number must not exceed 20 characters")
    @Schema(description = "Ward number", example = "W001")
    private String wardNumber;

    @Size(max = 100, message = "Ward name must not exceed 100 characters")
    @Schema(description = "Ward name", example = "General Ward")
    private String wardName;

    @Schema(description = "Ward type", example = "GENERAL")
    private WardDetails.WardTypeEnum wardType;

    @Schema(description = "Floor number", example = "2")
    private Short floorNumber;

    @Size(max = 50, message = "Wing must not exceed 50 characters")
    @Schema(description = "Wing", example = "North")
    private String wing;

    @NotNull(message = "Total beds is required")
    @Positive(message = "Total beds must be positive")
    @Schema(description = "Total number of beds", example = "20")
    private Integer totalBeds;

    @Schema(description = "Air conditioning status", example = "false")
    private Boolean isAc;

    @Schema(description = "Attached bathroom status", example = "true")
    private Boolean hasAttachedBath;

    @Schema(description = "Additional notes", example = "Near emergency exit")
    private String notes;

    @Schema(description = "Active status", example = "true")
    private Boolean active;

    @Schema(description = "Created by", example = "admin")
    private String createdBy;

    @Schema(description = "Created on", example = "2023-01-01T10:00:00")
    private String createdOn;

    @Schema(description = "Modified by", example = "admin")
    private String modifiedBy;

    @Schema(description = "Modified on", example = "2023-01-02T10:00:00")
    private String modifiedOn;
}
