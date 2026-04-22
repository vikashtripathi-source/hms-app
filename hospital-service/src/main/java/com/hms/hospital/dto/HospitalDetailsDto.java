package com.hms.hospital.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Hospital Details DTO")
public class HospitalDetailsDto {

    private Long id;

    @NotBlank(message = "Hospital UID is required")
    @Size(max = 20, message = "Hospital UID must not exceed 20 characters")
    @Schema(description = "Hospital Unique Identification Number", example = "HMS2024001")
    private String huid;

    @NotBlank(message = "Hospital name is required")
    @Size(max = 200, message = "Hospital name must not exceed 200 characters")
    @Schema(description = "Hospital name", example = "City General Hospital")
    private String hospitalName;

    @Size(max = 60, message = "Short name must not exceed 60 characters")
    @Schema(description = "Short name of hospital", example = "CGH")
    private String shortName;

    @Size(max = 200, message = "Speciality focus must not exceed 200 characters")
    @Schema(description = "Speciality focus of hospital", example = "Multi-speciality")
    private String specialityFocus;

    @Schema(description = "Year of establishment", example = "1995")
    private Integer establishedYear;

    @Schema(description = "URL of hospital logo", example = "https://example.com/logo.png")
    private String logoUrl;

    @Size(max = 200, message = "Tagline must not exceed 200 characters")
    @Schema(description = "Hospital tagline", example = "Healthcare with Compassion")
    private String tagline;

    @NotBlank(message = "Primary phone number is required")
    @Pattern(regexp = "^\\+?[0-9]{10,20}$", message = "Invalid phone number format")
    @Schema(description = "Primary phone number", example = "+912212345678")
    private String phonePrimary;

    @Pattern(regexp = "^\\+?[0-9]{10,20}$", message = "Invalid phone number format")
    @Schema(description = "Secondary phone number", example = "+912212345679")
    private String phoneSecondary;

    @Pattern(regexp = "^\\+?[0-9]{10,20}$", message = "Invalid phone number format")
    @Schema(description = "Emergency phone number", example = "+912212345999")
    private String phoneEmergency;

    @Email(message = "Invalid email format")
    @Schema(description = "General email address", example = "info@cghospital.com")
    private String emailGeneral;

    @Email(message = "Invalid email format")
    @Schema(description = "Billing email address", example = "billing@cghospital.com")
    private String emailBilling;

    @Email(message = "Invalid email format")
    @Schema(description = "HR email address", example = "hr@cghospital.com")
    private String emailHr;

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
