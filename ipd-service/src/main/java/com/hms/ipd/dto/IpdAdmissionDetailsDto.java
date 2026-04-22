package com.hms.ipd.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "IPD Admission Details Data Transfer Object")
public class IpdAdmissionDetailsDto {

    @Schema(description = "Admission ID", example = "1")
    private Long id;

    @NotBlank(message = "Admission number is required")
    @Size(max = 30, message = "Admission number must not exceed 30 characters")
    @Pattern(regexp = "^[A-Z0-9-]+$", message = "Admission number should contain only uppercase letters, numbers, and hyphens")
    @Schema(description = "Admission number", example = "IPD-2024-001")
    private String admissionNo;

    @NotNull(message = "Patient ID is required")
    @Positive(message = "Patient ID must be positive")
    @Schema(description = "Patient ID", example = "1")
    private Integer patientId;

    @NotNull(message = "Admitting doctor ID is required")
    @Positive(message = "Admitting doctor ID must be positive")
    @Schema(description = "Admitting doctor ID", example = "1")
    private Integer admittingDoctorId;

    @NotNull(message = "Department ID is required")
    @Positive(message = "Department ID must be positive")
    @Schema(description = "Department ID", example = "1")
    private Integer departmentId;

    @Positive(message = "OPD ID must be positive")
    @Schema(description = "OPD ID", example = "1")
    private Integer opdId;

    @NotNull(message = "Bed ID is required")
    @Positive(message = "Bed ID must be positive")
    @Schema(description = "Bed ID", example = "1")
    private Integer bedId;

    @NotNull(message = "Ward ID is required")
    @Positive(message = "Ward ID must be positive")
    @Schema(description = "Ward ID", example = "1")
    private Integer wardId;

    @NotNull(message = "Admission date is required")
    @PastOrPresent(message = "Admission date must be in past or present")
    @Schema(description = "Admission date", example = "2024-04-21T10:30:00")
    private LocalDateTime admissionDate;

    @Future(message = "Discharge date must be in future")
    @Schema(description = "Discharge date", example = "2024-04-25T12:00:00")
    private LocalDateTime dischargeDate;

    @NotBlank(message = "IPD status is required")
    @Size(max = 50, message = "IPD status must not exceed 50 characters")
    @Schema(description = "IPD status", example = "Admitted")
    private String ipdStatus;

    @Positive(message = "Discharged by ID must be positive")
    @Schema(description = "Discharged by", example = "1")
    private Integer dischargedBy;

    @Schema(description = "Created by", example = "admin")
    private String createdBy;

    @Schema(description = "Modified by", example = "admin")
    private String modifiedBy;
}
