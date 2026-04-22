package com.hms.staff.entity;

import com.hms.common.entity.BaseEntity;
import com.hms.common.enums.BloodGroupEnum;
import com.hms.common.enums.GenderEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.time.LocalDate;

@Entity
@Table(name = "staff_details", schema = "th_hms_db")
@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Schema(description = "Staff entity")
public class Staff extends BaseEntity {

    @Column(name = "uuid", unique = true, nullable = false, length = 100)
    @Schema(description = "Unique identifier for staff", example = "550e8400-e29b-41d4-a716-446655440000")
    private String uuid;

    @Column(name = "role_id", nullable = false)
    @Schema(description = "Role ID", example = "1")
    private Integer roleId;

    @Column(name = "department_id", nullable = false)
    @Schema(description = "Department ID", example = "1")
    private Integer departmentId;

    @Column(name = "first_name", nullable = false, length = 80)
    @Schema(description = "First name of staff", example = "John")
    private String firstName;

    @Column(name = "last_name", nullable = false, length = 80)
    @Schema(description = "Last name of staff", example = "Smith")
    private String lastName;

    @Enumerated(EnumType.STRING)
    @Column(name = "gender", nullable = false)
    @Schema(description = "Gender of staff", example = "MALE")
    private GenderEnum gender;

    @Column(name = "date_of_birth", nullable = false)
    @Schema(description = "Date of birth of staff", example = "1985-05-15")
    private LocalDate dateOfBirth;

    @Enumerated(EnumType.STRING)
    @Column(name = "blood_group")
    @Schema(description = "Blood group", example = "O_POSITIVE")
    private BloodGroupEnum bloodGroup;

    @Column(name = "marital_status")
    @Schema(description = "Marital status", example = "Married")
    private String maritalStatus;

    @Column(name = "nationality", length = 60)
    @Schema(description = "Nationality", example = "Indian")
    private String nationality;

    @Column(name = "photo_url", columnDefinition = "TEXT")
    @Schema(description = "URL of staff photo", example = "https://example.com/photos/staff1.jpg")
    private String photoUrl;

    @Column(name = "phone_primary", nullable = false, length = 20)
    @Schema(description = "Primary phone number", example = "+919876543210")
    private String phonePrimary;

    @Column(name = "phone_secondary", length = 20)
    @Schema(description = "Secondary phone number", example = "+919876543211")
    private String phoneSecondary;

    @Column(name = "email", nullable = false, length = 150)
    @Schema(description = "Email address", example = "john.smith@hms.com")
    private String email;

    @Column(name = "emergency_contact", nullable = false, length = 20)
    @Schema(description = "Emergency contact phone", example = "+919876543212")
    private String emergencyContact;

    @Column(name = "address_line1", length = 200)
    @Schema(description = "Address line 1", example = "123 Staff Quarters")
    private String addressLine1;

    @Column(name = "address_line2", length = 200)
    @Schema(description = "Address line 2", example = "Near Hospital")
    private String addressLine2;

    @Column(name = "city", length = 80)
    @Schema(description = "City", example = "Mumbai")
    private String city;

    @Column(name = "state", length = 80)
    @Schema(description = "State", example = "Maharashtra")
    private String state;

    @Column(name = "pincode", length = 10)
    @Schema(description = "Pincode", example = "400001")
    private String pincode;

    @Column(name = "date_of_joining", nullable = false)
    @Schema(description = "Date of joining", example = "2020-01-15")
    private LocalDate dateOfJoining;

    @Column(name = "date_of_leaving")
    @Schema(description = "Date of leaving", example = "2024-12-31")
    private LocalDate dateOfLeaving;

    @Column(name = "employment_status", nullable = false)
    @Schema(description = "Employment status", example = "Active")
    private String employmentStatus;

    @Column(name = "password", columnDefinition = "TEXT")
    @Schema(description = "Password", example = "encrypted_password")
    private String password;
}
