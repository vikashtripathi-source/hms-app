package com.hms.reception.dto;

import com.hms.reception.entity.WalkInPatient;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Walk-in Patient Create DTO for registering new walk-in patients")
public class WalkInPatientCreateDto {

    @Schema(description = "Existing patient ID", example = "123")
    private Long patientId;

    @NotBlank(message = "First name is required")
    @Schema(description = "First name", example = "John", required = true)
    private String firstName;

    @NotBlank(message = "Last name is required")
    @Schema(description = "Last name", example = "Doe", required = true)
    private String lastName;

    @NotBlank(message = "Phone number is required")
    @Schema(description = "Phone number", example = "+919876543210", required = true)
    private String phoneNumber;

    @Schema(description = "Email address", example = "john.doe@example.com")
    private String email;

    @Schema(description = "Date of birth", example = "1985-05-15")
    private LocalDate dateOfBirth;

    @NotNull(message = "Gender is required")
    @Schema(description = "Gender", example = "MALE", required = true)
    private WalkInPatient.Gender gender;

    @NotBlank(message = "Chief complaint is required")
    @Schema(description = "Chief complaint", example = "Severe headache and fever", required = true)
    private String chiefComplaint;

    @Schema(description = "Symptoms description", example = "Headache, fever, body pain for 2 days")
    private String symptoms;

    @NotNull(message = "Severity is required")
    @Schema(description = "Severity level", example = "MODERATE", required = true)
    private WalkInPatient.Severity severity;

    @Schema(description = "Preferred department ID", example = "1")
    private Long preferredDepartmentId;

    @Schema(description = "Preferred department name", example = "General Medicine")
    private String preferredDepartmentName;

    @Schema(description = "Preferred doctor ID", example = "456")
    private Long preferredDoctorId;

    @Schema(description = "Preferred doctor name", example = "Dr. Smith")
    private String preferredDoctorName;

    @Schema(description = "Is this a new patient", example = "true")
    private Boolean isNewPatient = true;

    @Schema(description = "Insurance information", example = "Insurance: ABC Health, Policy #12345")
    private String insuranceDetails;

    @Schema(description = "Emergency contact name", example = "Jane Doe")
    private String emergencyContactName;

    @Schema(description = "Emergency contact phone", example = "+919876543211")
    private String emergencyContactPhone;

    @Schema(description = "Emergency contact relation", example = "Spouse")
    private String emergencyContactRelation;

    @NotNull(message = "Receptionist ID is required")
    @Schema(description = "Receptionist ID who registered the walk-in", example = "101", required = true)
    private Long receptionistId;

    @NotBlank(message = "Receptionist name is required")
    @Schema(description = "Receptionist name", example = "Jane Smith", required = true)
    private String receptionistName;
}
