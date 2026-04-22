package com.hms.ipd.entity;

import com.hms.common.entity.BaseEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "ipd_admission_details", schema = "th_hms_db")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Schema(description = "IPD Admission Details entity")
public class IpdAdmissionDetails extends BaseEntity {

    @Column(name = "admission_no", unique = true, nullable = false, length = 30)
    @Schema(description = "Admission number", example = "IPD-2024-001")
    private String admissionNo;

    @Column(name = "patient_id", nullable = false)
    @Schema(description = "Patient ID", example = "1")
    private Integer patientId;

    @Column(name = "admitting_doctor_id", nullable = false)
    @Schema(description = "Admitting doctor ID", example = "1")
    private Integer admittingDoctorId;

    @Column(name = "department_id", nullable = false)
    @Schema(description = "Department ID", example = "1")
    private Integer departmentId;

    @Column(name = "opd_id")
    @Schema(description = "OPD ID", example = "1")
    private Integer opdId;

    @Column(name = "bed_id", nullable = false)
    @Schema(description = "Bed ID", example = "1")
    private Integer bedId;

    @Column(name = "ward_id", nullable = false)
    @Schema(description = "Ward ID", example = "1")
    private Integer wardId;

    @Column(name = "admission_date", nullable = false)
    @Schema(description = "Admission date", example = "2024-04-21T10:30:00")
    private java.time.LocalDateTime admissionDate;

    @Column(name = "discharge_date")
    @Schema(description = "Discharge date", example = "2024-04-25T12:00:00")
    private java.time.LocalDateTime dischargeDate;

    @Column(name = "ipd_status", nullable = false)
    @Schema(description = "IPD status", example = "Admitted")
    private String ipdStatus;

    @Column(name = "discharged_by")
    @Schema(description = "Discharged by", example = "1")
    private Integer dischargedBy;
}
