package com.hms.staff.dto;

import com.hms.common.enums.BloodGroupEnum;
import com.hms.common.enums.GenderEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import org.hibernate.validator.constraints.URL;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Staff Data Transfer Object")
public class StaffDto {

    @Schema(description = "Staff ID", example = "1")
    private Long id;

    @NotBlank(message = "UUID is required")
    @Size(max = 100, message = "UUID must not exceed 100 characters")
    @Schema(description = "Unique identifier for staff", example = "550e8400-e29b-41d4-a716-446655440000")
    private String uuid;

    @NotNull(message = "Role ID is required")
    @Positive(message = "Role ID must be positive")
    @Schema(description = "Role ID", example = "1")
    private Integer roleId;

    @NotNull(message = "Department ID is required")
    @Positive(message = "Department ID must be positive")
    @Schema(description = "Department ID", example = "1")
    private Integer departmentId;

    @NotBlank(message = "First name is required")
    @Size(max = 80, message = "First name must not exceed 80 characters")
    @Pattern(regexp = "^[a-zA-Z\\s]+$", message = "First name should contain only letters and spaces")
    @Schema(description = "First name of staff", example = "John")
    private String firstName;

    @NotBlank(message = "Last name is required")
    @Size(max = 80, message = "Last name must not exceed 80 characters")
    @Pattern(regexp = "^[a-zA-Z\\s]+$", message = "Last name should contain only letters and spaces")
    @Schema(description = "Last name of staff", example = "Smith")
    private String lastName;

    @NotNull(message = "Gender is required")
    @Schema(description = "Gender of staff", example = "MALE")
    private GenderEnum gender;

    @NotNull(message = "Date of birth is required")
    @Past(message = "Date of birth must be in the past")
    @Schema(description = "Date of birth of staff", example = "1985-05-15")
    private LocalDate dateOfBirth;

    @Schema(description = "Blood group", example = "O_POSITIVE")
    private BloodGroupEnum bloodGroup;

    @Size(max = 50, message = "Marital status must not exceed 50 characters")
    @Schema(description = "Marital status", example = "Married")
    private String maritalStatus;

    @Size(max = 60, message = "Nationality must not exceed 60 characters")
    @Schema(description = "Nationality", example = "Indian")
    private String nationality;

    @URL(message = "Photo URL must be a valid URL")
    @Schema(description = "URL of staff photo", example = "https://example.com/photos/staff1.jpg")
    private String photoUrl;

    @NotBlank(message = "Primary phone number is required")
    @Pattern(regexp = "^[+]?[0-9]{10,15}$", message = "Phone number must be 10-15 digits, can start with +")
    @Schema(description = "Primary phone number", example = "+919876543210")
    private String phonePrimary;

    @Pattern(regexp = "^[+]?[0-9]{10,15}$", message = "Phone number must be 10-15 digits, can start with +")
    @Schema(description = "Secondary phone number", example = "+919876543211")
    private String phoneSecondary;

    @NotBlank(message = "Email is required")
    @Email(message = "Email should be valid")
    @Size(max = 150, message = "Email must not exceed 150 characters")
    @Schema(description = "Email address", example = "john.smith@hms.com")
    private String email;

    @NotBlank(message = "Emergency contact is required")
    @Pattern(regexp = "^[+]?[0-9]{10,15}$", message = "Phone number must be 10-15 digits, can start with +")
    @Schema(description = "Emergency contact phone", example = "+919876543212")
    private String emergencyContact;

    @Size(max = 200, message = "Address line 1 must not exceed 200 characters")
    @Schema(description = "Address line 1", example = "123 Staff Quarters")
    private String addressLine1;

    @Size(max = 200, message = "Address line 2 must not exceed 200 characters")
    @Schema(description = "Address line 2", example = "Near Hospital")
    private String addressLine2;

    @Size(max = 80, message = "City must not exceed 80 characters")
    @Schema(description = "City", example = "Mumbai")
    private String city;

    @Size(max = 80, message = "State must not exceed 80 characters")
    @Schema(description = "State", example = "Maharashtra")
    private String state;

    @Pattern(regexp = "^[0-9]{6}$", message = "Pincode must be 6 digits")
    @Schema(description = "Pincode", example = "400001")
    private String pincode;

    @NotNull(message = "Date of joining is required")
    @PastOrPresent(message = "Date of joining must be in the past or present")
    @Schema(description = "Date of joining", example = "2020-01-15")
    private LocalDate dateOfJoining;

    @Future(message = "Date of leaving must be in the future")
    @Schema(description = "Date of leaving", example = "2024-12-31")
    private LocalDate dateOfLeaving;

    @NotBlank(message = "Employment status is required")
    @Size(max = 50, message = "Employment status must not exceed 50 characters")
    @Schema(description = "Employment status", example = "Active")
    private String employmentStatus;

    @Size(min = 8, message = "Password must be at least 8 characters long")
    @Pattern(regexp = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=!])(?=\\S+$).*$", 
             message = "Password must contain at least one digit, one lowercase, one uppercase letter, and one special character")
    @Schema(description = "Password", example = "SecurePass123!")
    private String password;

    @Schema(description = "Created by", example = "admin")
    private String createdBy;

    @Schema(description = "Modified by", example = "admin")
    private String modifiedBy;

    @Schema(description = "Active status", example = "true")
    private Boolean active;
}
