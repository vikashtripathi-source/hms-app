package com.hms.staff.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Staff Professional Details Data Transfer Object")
public class StaffProfessionalDetailsDto {

    @Schema(description = "Professional details ID", example = "1")
    private Long id;

    @NotNull(message = "Staff ID is required")
    @Positive(message = "Staff ID must be positive")
    @Schema(description = "Staff ID", example = "1")
    private Integer staffId;

    @Size(max = 100, message = "Primary qualification must not exceed 100 characters")
    @Schema(description = "Primary qualification", example = "MBBS")
    private String primaryQualification;

    @Size(max = 150, message = "Specialisation must not exceed 150 characters")
    @Schema(description = "Specialisation", example = "Cardiology")
    private String specialisation;

    @Size(max = 150, message = "Medical council name must not exceed 150 characters")
    @Schema(description = "Medical council name", example = "Medical Council of India")
    private String medicalCouncilName;

    @Size(max = 60, message = "Registration number must not exceed 60 characters")
    @Pattern(regexp = "^[A-Z0-9-]+$", message = "Registration number should contain only uppercase letters, numbers, and hyphens")
    @Schema(description = "Registration number", example = "MCI-123456")
    private String registrationNumber;

    @Future(message = "Registration validity date must be in the future")
    @Schema(description = "Registration validity date", example = "2025-12-31")
    private LocalDate registrationValidUntil;

    @DecimalMin(value = "0.0", message = "Experience years must be positive")
    @DecimalMax(value = "99.9", message = "Experience years must be less than 100")
    @Digits(integer = 2, fraction = 1, message = "Experience years must have maximum 1 decimal place")
    @Schema(description = "Total experience in years", example = "15.5")
    private BigDecimal totalExperienceYears;

    @Size(max = 200, message = "Previous employer must not exceed 200 characters")
    @Schema(description = "Previous employer", example = "City Hospital")
    private String previousEmployer;

    @Size(max = 150, message = "Previous designation must not exceed 150 characters")
    @Schema(description = "Previous designation", example = "Senior Doctor")
    private String previousDesignation;

    @Size(max = 1000, message = "Remarks must not exceed 1000 characters")
    @Schema(description = "Additional remarks", example = "Excellent performance record")
    private String remarks;

    @Schema(description = "Created by", example = "admin")
    private String createdBy;

    @Schema(description = "Modified by", example = "admin")
    private String modifiedBy;
}
