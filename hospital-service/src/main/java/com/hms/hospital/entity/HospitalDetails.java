package com.hms.hospital.entity;

import com.hms.common.entity.BaseEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.time.Year;

@Entity
@Table(name = "hospital_details", schema = "th_hms_db", 
       uniqueConstraints = {
           @UniqueConstraint(columnNames = "huid"),
           @UniqueConstraint(columnNames = "hospital_name")
       })
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Schema(description = "Hospital Details entity")
public class HospitalDetails extends BaseEntity {

    @Column(name = "huid", unique = true, nullable = false, length = 20)
    @Schema(description = "Hospital Unique Identification Number", example = "HMS2024001")
    private String huid;

    @Column(name = "hospital_name", unique = true, nullable = false, length = 200)
    @Schema(description = "Hospital name", example = "City General Hospital")
    private String hospitalName;

    @Column(name = "short_name", length = 60)
    @Schema(description = "Short name of hospital", example = "CGH")
    private String shortName;

    @Column(name = "speciality_focus", length = 200)
    @Schema(description = "Speciality focus of hospital", example = "Multi-speciality")
    private String specialityFocus;

    @Column(name = "established_year", nullable = false)
    @Schema(description = "Year of establishment", example = "1995")
    private Year establishedYear;

    @Column(name = "logo_url", columnDefinition = "TEXT")
    @Schema(description = "URL of hospital logo", example = "https://example.com/logo.png")
    private String logoUrl;

    @Column(name = "tagline", length = 200)
    @Schema(description = "Hospital tagline", example = "Healthcare with Compassion")
    private String tagline;

    @Column(name = "phone_primary", nullable = false, length = 20)
    @Schema(description = "Primary phone number", example = "+912212345678")
    private String phonePrimary;

    @Column(name = "phone_secondary", length = 20)
    @Schema(description = "Secondary phone number", example = "+912212345679")
    private String phoneSecondary;

    @Column(name = "phone_emergency", length = 20)
    @Schema(description = "Emergency phone number", example = "+912212345999")
    private String phoneEmergency;

    @Column(name = "email_general", length = 150)
    @Schema(description = "General email address", example = "info@cghospital.com")
    private String emailGeneral;

    @Column(name = "email_billing", length = 150)
    @Schema(description = "Billing email address", example = "billing@cghospital.com")
    private String emailBilling;

    @Column(name = "email_hr", length = 150)
    @Schema(description = "HR email address", example = "hr@cghospital.com")
    private String emailHr;

    @Column(name = "active", nullable = false)
    @Schema(description = "Active status", example = "true")
    private Boolean active = true;
}
