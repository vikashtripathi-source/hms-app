package com.hms.reception.dto;

import com.hms.reception.entity.WalkInPatient;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Walk-in Patient DTO for managing walk-in patients")
public class WalkInPatientDto {

    private Long id;

    @Schema(description = "Walk-in number", example = "W2023001")
    private String walkInNumber;

    @Schema(description = "Existing patient ID", example = "123")
    private Long patientId;

    @Schema(description = "First name", example = "John")
    private String firstName;

    @Schema(description = "Last name", example = "Doe")
    private String lastName;

    @Schema(description = "Phone number", example = "+919876543210")
    private String phoneNumber;

    @Schema(description = "Email address", example = "john.doe@example.com")
    private String email;

    @Schema(description = "Date of birth", example = "1985-05-15")
    private LocalDate dateOfBirth;

    @Schema(description = "Gender", example = "MALE")
    private WalkInPatient.Gender gender;

    @Schema(description = "Chief complaint", example = "Severe headache and fever")
    private String chiefComplaint;

    @Schema(description = "Symptoms description", example = "Headache, fever, body pain for 2 days")
    private String symptoms;

    @Schema(description = "Severity level", example = "MODERATE")
    private WalkInPatient.Severity severity;

    @Schema(description = "Preferred department ID", example = "1")
    private Long preferredDepartmentId;

    @Schema(description = "Preferred department name", example = "General Medicine")
    private String preferredDepartmentName;

    @Schema(description = "Preferred doctor ID", example = "456")
    private Long preferredDoctorId;

    @Schema(description = "Preferred doctor name", example = "Dr. Smith")
    private String preferredDoctorName;

    @Schema(description = "Walk-in status", example = "WAITING")
    private WalkInPatient.WalkInStatus status;

    @Schema(description = "Arrival time", example = "2023-01-02T09:30:00")
    private LocalDateTime arrivalTime;

    @Schema(description = "Triage completion time", example = "2023-01-02T09:35:00")
    private LocalDateTime triageTime;

    @Schema(description = "Time assigned to doctor", example = "2023-01-02T09:45:00")
    private LocalDateTime assignedTime;

    @Schema(description = "Time consultation completed", example = "2023-01-02T10:30:00")
    private LocalDateTime completedTime;

    @Schema(description = "Estimated wait time in minutes", example = "30")
    private Integer estimatedWaitTimeMinutes;

    @Schema(description = "Actual wait time in minutes", example = "15")
    private Integer actualWaitTimeMinutes;

    @Schema(description = "Triage assessment notes", example = "Vital signs normal, no immediate emergency")
    private String triageNotes;

    @Schema(description = "Triage nurse ID", example = "789")
    private Long triageNurseId;

    @Schema(description = "Triage nurse name", example = "Nurse Johnson")
    private String triageNurseName;

    @Schema(description = "Receptionist ID who registered the walk-in", example = "101")
    private Long receptionistId;

    @Schema(description = "Receptionist name", example = "Jane Smith")
    private String receptionistName;

    @Schema(description = "Is this a new patient", example = "true")
    private Boolean isNewPatient;

    @Schema(description = "Insurance information", example = "Insurance: ABC Health, Policy #12345")
    private String insuranceDetails;

    @Schema(description = "Emergency contact name", example = "Jane Doe")
    private String emergencyContactName;

    @Schema(description = "Emergency contact phone", example = "+919876543211")
    private String emergencyContactPhone;

    @Schema(description = "Emergency contact relation", example = "Spouse")
    private String emergencyContactRelation;

    @Schema(description = "Created by", example = "system")
    private String createdBy;

    @Schema(description = "Created on", example = "2023-01-01T10:00:00")
    private LocalDateTime createdOn;

    @Schema(description = "Modified by", example = "system")
    private String modifiedBy;

    @Schema(description = "Modified on", example = "2023-01-02T10:00:00")
    private LocalDateTime modifiedOn;
}
