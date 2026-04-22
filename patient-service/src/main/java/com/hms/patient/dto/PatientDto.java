package com.hms.patient.dto;

import com.hms.common.enums.BloodGroupEnum;
import com.hms.common.enums.GenderEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

import java.time.LocalDate;

@Schema(description = "Patient Data Transfer Object")
public class PatientDto {

    @Schema(description = "Patient ID", example = "1")
    private Long id;

    @NotBlank(message = "UHID is required")
    @Size(max = 20, message = "UHID must not exceed 20 characters")
    @Schema(description = "Unique Hospital Identification Number", example = "UHID2024001")
    private String uhid;

    @NotBlank(message = "First name is required")
    @Size(max = 80, message = "First name must not exceed 80 characters")
    @Pattern(regexp = "^[a-zA-Z\\s]+$", message = "First name should contain only letters and spaces")
    @Schema(description = "First name of the patient", example = "John")
    private String firstName;

    @NotBlank(message = "Last name is required")
    @Size(max = 80, message = "Last name must not exceed 80 characters")
    @Pattern(regexp = "^[a-zA-Z\\s]+$", message = "Last name should contain only letters and spaces")
    @Schema(description = "Last name of the patient", example = "Doe")
    private String lastName;

    @NotNull(message = "Gender is required")
    @Schema(description = "Gender of the patient", example = "MALE")
    private GenderEnum gender;

    @Past(message = "Date of birth must be in the past")
    @Schema(description = "Date of birth of the patient", example = "1990-01-15")
    private LocalDate dateOfBirth;

    @Min(value = 0, message = "Age must be positive")
    @Max(value = 150, message = "Age must be less than 150")
    @Schema(description = "Age in years", example = "34")
    private Short ageYears;

    @Schema(description = "Blood group", example = "O_POSITIVE")
    private BloodGroupEnum bloodGroup;

    @Size(max = 50, message = "Marital status must not exceed 50 characters")
    @Schema(description = "Marital status", example = "Single")
    private String maritalStatus;

    @Size(max = 60, message = "Nationality must not exceed 60 characters")
    @Schema(description = "Nationality", example = "Indian")
    private String nationality;

    @Size(max = 100, message = "Occupation must not exceed 100 characters")
    @Schema(description = "Occupation", example = "Software Engineer")
    private String occupation;

    @Schema(description = "URL of patient photo", example = "https://example.com/photos/patient1.jpg")
    private String photoUrl;

    @Pattern(regexp = "^[0-9]{12}$", message = "Aadhar number must be 12 digits")
    @Schema(description = "Aadhar number", example = "123456789012")
    private String aadharNumber;

    @Pattern(regexp = "^[A-Z0-9]{7,9}$", message = "Passport number must be 7-9 alphanumeric characters")
    @Schema(description = "Passport number", example = "P1234567")
    private String passportNumber;

    @Size(max = 50, message = "Patient type must not exceed 50 characters")
    @Schema(description = "Patient type", example = "Regular")
    private String patientType;

    @NotBlank(message = "Primary phone number is required")
    @Pattern(regexp = "^[+]?[0-9]{10,15}$", message = "Phone number must be 10-15 digits, can start with +")
    @Schema(description = "Primary phone number", example = "+919876543210")
    private String phonePrimary;

    @Pattern(regexp = "^[+]?[0-9]{10,15}$", message = "Phone number must be 10-15 digits, can start with +")
    @Schema(description = "Secondary phone number", example = "+919876543211")
    private String phoneSecondary;

    @Email(message = "Email should be valid")
    @Size(max = 150, message = "Email must not exceed 150 characters")
    @Schema(description = "Email address", example = "john.doe@example.com")
    private String email;

    @Size(max = 200, message = "Address line 1 must not exceed 200 characters")
    @Schema(description = "Address line 1", example = "123 Main Street")
    private String addressLine1;

    @Size(max = 200, message = "Address line 2 must not exceed 200 characters")
    @Schema(description = "Address line 2", example = "Apartment 4B")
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

    @Size(max = 150, message = "Relative name must not exceed 150 characters")
    @Schema(description = "Emergency contact name", example = "Jane Doe")
    private String relativeName;

    @Size(max = 60, message = "Relative relation must not exceed 60 characters")
    @Schema(description = "Relation with emergency contact", example = "Spouse")
    private String relativeRelation;

    @Pattern(regexp = "^[+]?[0-9]{10,15}$", message = "Phone number must be 10-15 digits, can start with +")
    @Schema(description = "Emergency contact phone", example = "+919876543212")
    private String relativePhone;

    @Schema(description = "Created by", example = "admin")
    private String createdBy;

    @Schema(description = "Modified by", example = "admin")
    private String modifiedBy;

    @Schema(description = "Active status", example = "true")
    private Boolean active;

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getUhid() { return uhid; }
    public void setUhid(String uhid) { this.uhid = uhid; }
    
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    
    public GenderEnum getGender() { return gender; }
    public void setGender(GenderEnum gender) { this.gender = gender; }
    
    public LocalDate getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(LocalDate dateOfBirth) { this.dateOfBirth = dateOfBirth; }
    
    public Short getAgeYears() { return ageYears; }
    public void setAgeYears(Short ageYears) { this.ageYears = ageYears; }
    
    public BloodGroupEnum getBloodGroup() { return bloodGroup; }
    public void setBloodGroup(BloodGroupEnum bloodGroup) { this.bloodGroup = bloodGroup; }
    
    public String getMaritalStatus() { return maritalStatus; }
    public void setMaritalStatus(String maritalStatus) { this.maritalStatus = maritalStatus; }
    
    public String getNationality() { return nationality; }
    public void setNationality(String nationality) { this.nationality = nationality; }
    
    public String getOccupation() { return occupation; }
    public void setOccupation(String occupation) { this.occupation = occupation; }
    
    public String getPhotoUrl() { return photoUrl; }
    public void setPhotoUrl(String photoUrl) { this.photoUrl = photoUrl; }
    
    public String getAadharNumber() { return aadharNumber; }
    public void setAadharNumber(String aadharNumber) { this.aadharNumber = aadharNumber; }
    
    public String getPassportNumber() { return passportNumber; }
    public void setPassportNumber(String passportNumber) { this.passportNumber = passportNumber; }
    
    public String getPatientType() { return patientType; }
    public void setPatientType(String patientType) { this.patientType = patientType; }
    
    public String getPhonePrimary() { return phonePrimary; }
    public void setPhonePrimary(String phonePrimary) { this.phonePrimary = phonePrimary; }
    
    public String getPhoneSecondary() { return phoneSecondary; }
    public void setPhoneSecondary(String phoneSecondary) { this.phoneSecondary = phoneSecondary; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getAddressLine1() { return addressLine1; }
    public void setAddressLine1(String addressLine1) { this.addressLine1 = addressLine1; }
    
    public String getAddressLine2() { return addressLine2; }
    public void setAddressLine2(String addressLine2) { this.addressLine2 = addressLine2; }
    
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    
    public String getState() { return state; }
    public void setState(String state) { this.state = state; }
    
    public String getPincode() { return pincode; }
    public void setPincode(String pincode) { this.pincode = pincode; }
    
    public String getRelativeName() { return relativeName; }
    public void setRelativeName(String relativeName) { this.relativeName = relativeName; }
    
    public String getRelativeRelation() { return relativeRelation; }
    public void setRelativeRelation(String relativeRelation) { this.relativeRelation = relativeRelation; }
    
    public String getRelativePhone() { return relativePhone; }
    public void setRelativePhone(String relativePhone) { this.relativePhone = relativePhone; }
    
    public Boolean getActive() { return active; }
    public void setActive(Boolean active) { this.active = active; }
    
    public String getCreatedBy() { return createdBy; }
    public void setCreatedBy(String createdBy) { this.createdBy = createdBy; }
    
    public String getModifiedBy() { return modifiedBy; }
    public void setModifiedBy(String modifiedBy) { this.modifiedBy = modifiedBy; }
}
