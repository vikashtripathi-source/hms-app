package com.hms.staff.entity;

import com.hms.common.entity.BaseEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;

@Entity
@Table(name = "staff_professional_details", schema = "th_hms_db")
@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Schema(description = "Staff Professional Details entity")
public class StaffProfessionalDetails extends BaseEntity {

    @Column(name = "staff_id", nullable = false)
    @Schema(description = "Staff ID", example = "1")
    private Integer staffId;

    @Column(name = "primary_qualification")
    @Schema(description = "Primary qualification", example = "MBBS")
    private String primaryQualification;

    @Column(name = "specialisation", length = 150)
    @Schema(description = "Specialisation", example = "Cardiology")
    private String specialisation;

    @Column(name = "medical_council_name", length = 150)
    @Schema(description = "Medical council name", example = "Medical Council of India")
    private String medicalCouncilName;

    @Column(name = "registration_number", length = 60, unique = true)
    @Schema(description = "Registration number", example = "MCI-123456")
    private String registrationNumber;

    @Column(name = "registration_valid_until")
    @Schema(description = "Registration validity date", example = "2025-12-31")
    private java.time.LocalDate registrationValidUntil;

    @Column(name = "total_experience_years", precision = 4, scale = 1)
    @Schema(description = "Total experience in years", example = "15.5")
    private BigDecimal totalExperienceYears;

    @Column(name = "previous_employer", length = 200)
    @Schema(description = "Previous employer", example = "City Hospital")
    private String previousEmployer;

    @Column(name = "previous_designation", length = 150)
    @Schema(description = "Previous designation", example = "Senior Doctor")
    private String previousDesignation;

    @Column(name = "remarks", columnDefinition = "TEXT")
    @Schema(description = "Additional remarks", example = "Excellent performance record")
    private String remarks;
}
