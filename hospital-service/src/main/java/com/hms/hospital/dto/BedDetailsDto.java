package com.hms.hospital.dto;

import com.hms.hospital.entity.BedDetails;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Bed Details DTO")
public class BedDetailsDto {

    private Long id;

    @NotNull(message = "Ward room ID is required")
    @Schema(description = "Ward room ID", example = "1")
    private Integer wardRoomId;

    @NotBlank(message = "Bed number is required")
    @Size(max = 20, message = "Bed number must not exceed 20 characters")
    @Schema(description = "Bed number", example = "B001")
    private String bedNumber;

    @Schema(description = "Bed status", example = "AVAILABLE")
    private BedDetails.BedStatusEnum bedStatus;

    @Schema(description = "Active status", example = "true")
    private Boolean isActive;

    @Schema(description = "Created by", example = "admin")
    private String createdBy;

    @Schema(description = "Created on", example = "2023-01-01T10:00:00")
    private String createdOn;

    @Schema(description = "Modified by", example = "admin")
    private String modifiedBy;

    @Schema(description = "Modified on", example = "2023-01-02T10:00:00")
    private String modifiedOn;
}
