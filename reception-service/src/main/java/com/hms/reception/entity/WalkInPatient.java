package com.hms.reception.entity;

import com.hms.common.entity.BaseEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "walk_in_patients", schema = "th_hms_db")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Schema(description = "Walk-in Patient entity for managing unscheduled patient visits")
public class WalkInPatient extends BaseEntity {

    @Column(name = "walk_in_number", nullable = false, unique = true, length = 20)
    @Schema(description = "Walk-in number", example = "W2023001")
    private String walkInNumber;

    @Column(name = "patient_id")
    @Schema(description = "Existing patient ID", example = "123")
    private Long patientId;

    @Column(name = "first_name", nullable = false, length = 80)
    @Schema(description = "First name", example = "John")
    private String firstName;

    @Column(name = "last_name", nullable = false, length = 80)
    @Schema(description = "Last name", example = "Doe")
    private String lastName;

    @Column(name = "phone_number", nullable = false, length = 20)
    @Schema(description = "Phone number", example = "+919876543210")
    private String phoneNumber;

    @Column(name = "email", length = 150)
    @Schema(description = "Email address", example = "john.doe@example.com")
    private String email;

    @Column(name = "date_of_birth")
    @Schema(description = "Date of birth", example = "1985-05-15")
    private java.time.LocalDate dateOfBirth;

    @Column(name = "gender", nullable = false, length = 20)
    @Enumerated(EnumType.STRING)
    @Schema(description = "Gender", example = "MALE")
    private Gender gender;

    @Column(name = "chief_complaint", nullable = false, columnDefinition = "TEXT")
    @Schema(description = "Chief complaint", example = "Severe headache and fever")
    private String chiefComplaint;

    @Column(name = "symptoms", columnDefinition = "TEXT")
    @Schema(description = "Symptoms description", example = "Headache, fever, body pain for 2 days")
    private String symptoms;

    @Column(name = "severity", nullable = false, length = 20)
    @Enumerated(EnumType.STRING)
    @Schema(description = "Severity level", example = "MODERATE")
    private Severity severity;

    @Column(name = "preferred_department_id")
    @Schema(description = "Preferred department ID", example = "1")
    private Long preferredDepartmentId;

    @Column(name = "preferred_department_name", length = 150)
    @Schema(description = "Preferred department name", example = "General Medicine")
    private String preferredDepartmentName;

    @Column(name = "preferred_doctor_id")
    @Schema(description = "Preferred doctor ID", example = "456")
    private Long preferredDoctorId;

    @Column(name = "preferred_doctor_name", length = 200)
    @Schema(description = "Preferred doctor name", example = "Dr. Smith")
    private String preferredDoctorName;

    @Column(name = "status", nullable = false, length = 20)
    @Enumerated(EnumType.STRING)
    @Schema(description = "Walk-in status", example = "WAITING")
    private WalkInStatus status = WalkInStatus.WAITING;

    @Column(name = "arrival_time", nullable = false)
    @Schema(description = "Arrival time", example = "2023-01-02T09:30:00")
    private LocalDateTime arrivalTime;

    @Column(name = "triage_time")
    @Schema(description = "Triage completion time", example = "2023-01-02T09:35:00")
    private LocalDateTime triageTime;

    @Column(name = "assigned_time")
    @Schema(description = "Time assigned to doctor", example = "2023-01-02T09:45:00")
    private LocalDateTime assignedTime;

    @Column(name = "completed_time")
    @Schema(description = "Time consultation completed", example = "2023-01-02T10:30:00")
    private LocalDateTime completedTime;

    @Column(name = "estimated_wait_time_minutes")
    @Schema(description = "Estimated wait time in minutes", example = "30")
    private Integer estimatedWaitTimeMinutes;

    @Column(name = "actual_wait_time_minutes")
    @Schema(description = "Actual wait time in minutes", example = "15")
    private Integer actualWaitTimeMinutes;

    @Column(name = "triage_notes", columnDefinition = "TEXT")
    @Schema(description = "Triage assessment notes", example = "Vital signs normal, no immediate emergency")
    private String triageNotes;

    @Column(name = "triage_nurse_id")
    @Schema(description = "Triage nurse ID", example = "789")
    private Long triageNurseId;

    @Column(name = "triage_nurse_name", length = 200)
    @Schema(description = "Triage nurse name", example = "Nurse Johnson")
    private String triageNurseName;

    @Column(name = "receptionist_id", nullable = false)
    @Schema(description = "Receptionist ID who registered the walk-in", example = "101")
    private Long receptionistId;

    @Column(name = "receptionist_name", nullable = false, length = 200)
    @Schema(description = "Receptionist name", example = "Jane Smith")
    private String receptionistName;

    @Column(name = "is_new_patient", nullable = false)
    @Schema(description = "Is this a new patient", example = "true")
    private Boolean isNewPatient = true;

    @Column(name = "insurance_details", columnDefinition = "TEXT")
    @Schema(description = "Insurance information", example = "Insurance: ABC Health, Policy #12345")
    private String insuranceDetails;

    @Column(name = "emergency_contact_name", length = 150)
    @Schema(description = "Emergency contact name", example = "Jane Doe")
    private String emergencyContactName;

    @Column(name = "emergency_contact_phone", length = 20)
    @Schema(description = "Emergency contact phone", example = "+919876543211")
    private String emergencyContactPhone;

    @Column(name = "emergency_contact_relation", length = 50)
    @Schema(description = "Emergency contact relation", example = "Spouse")
    private String emergencyContactRelation;

    public enum Gender {
        MALE, FEMALE, OTHER
    }

    public enum Severity {
        LOW, MILD, MODERATE, SEVERE, CRITICAL
    }

    public enum WalkInStatus {
        WAITING, TRIAGE, ASSIGNED, IN_PROGRESS, COMPLETED, CANCELLED, LEFT_WITHOUT_SEEN
    }
}
