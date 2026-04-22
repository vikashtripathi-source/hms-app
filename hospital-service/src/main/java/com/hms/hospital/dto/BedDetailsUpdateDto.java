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
@Schema(description = "Bed Details Update DTO")
public class BedDetailsUpdateDto {

    @NotNull(message = "Ward room ID is required")
    @Schema(description = "Ward room ID", example = "1", required = true)
    private Integer wardRoomId;

    @NotBlank(message = "Bed number is required")
    @Size(max = 20, message = "Bed number must not exceed 20 characters")
    @Schema(description = "Bed number", example = "B001", required = true)
    private String bedNumber;

    @Schema(description = "Bed status", example = "AVAILABLE")
    private BedDetails.BedStatusEnum bedStatus;

    @Schema(description = "Active status", example = "true")
    private Boolean isActive;
}
