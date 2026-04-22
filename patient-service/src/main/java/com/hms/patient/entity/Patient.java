package com.hms.patient.entity;

import com.hms.common.entity.BaseEntity;
import com.hms.common.enums.BloodGroupEnum;
import com.hms.common.enums.GenderEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "patient_details", schema = "th_hms_db")
@Schema(description = "Patient entity")
public class Patient extends BaseEntity {

    @Column(name = "uhid", unique = true, nullable = false, length = 20)
    @Schema(description = "Unique Hospital Identification Number", example = "UHID2024001")
    private String uhid;

    @Column(name = "first_name", nullable = false, length = 80)
    @Schema(description = "First name of the patient", example = "John")
    private String firstName;

    @Column(name = "last_name", nullable = false, length = 80)
    @Schema(description = "Last name of the patient", example = "Doe")
    private String lastName;

    @Enumerated(EnumType.STRING)
    @Column(name = "gender", nullable = false)
    @Schema(description = "Gender of the patient", example = "MALE")
    private GenderEnum gender;

    @Column(name = "date_of_birth")
    @Schema(description = "Date of birth of the patient", example = "1990-01-15")
    private LocalDate dateOfBirth;

    @Column(name = "age_years")
    @Schema(description = "Age in years", example = "34")
    private Short ageYears;

    @Enumerated(EnumType.STRING)
    @Column(name = "blood_group")
    @Schema(description = "Blood group", example = "O_POSITIVE")
    private BloodGroupEnum bloodGroup;

    @Column(name = "marital_status")
    @Schema(description = "Marital status", example = "Single")
    private String maritalStatus;

    @Column(name = "nationality", length = 60)
    @Schema(description = "Nationality", example = "Indian")
    private String nationality;

    @Column(name = "occupation", length = 100)
    @Schema(description = "Occupation", example = "Software Engineer")
    private String occupation;

    @Column(name = "photo_url", columnDefinition = "TEXT")
    @Schema(description = "URL of patient photo", example = "https://example.com/photos/patient1.jpg")
    private String photoUrl;

    @Column(name = "aadhar_number", length = 20)
    @Schema(description = "Aadhar number", example = "123456789012")
    private String aadharNumber;

    @Column(name = "passport_number", length = 30)
    @Schema(description = "Passport number", example = "P1234567")
    private String passportNumber;

    @Column(name = "patient_type")
    @Schema(description = "Patient type", example = "Regular")
    private String patientType;

    @Column(name = "phone_primary", nullable = false, length = 20)
    @Schema(description = "Primary phone number", example = "+919876543210")
    private String phonePrimary;

    @Column(name = "phone_secondary", length = 20)
    @Schema(description = "Secondary phone number", example = "+919876543211")
    private String phoneSecondary;

    @Column(name = "email", length = 150)
    @Schema(description = "Email address", example = "john.doe@example.com")
    private String email;

    @Column(name = "address_line1", length = 200)
    @Schema(description = "Address line 1", example = "123 Main Street")
    private String addressLine1;

    @Column(name = "address_line2", length = 200)
    @Schema(description = "Address line 2", example = "Apartment 4B")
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

    @Column(name = "relative_name", length = 150)
    @Schema(description = "Emergency contact name", example = "Jane Doe")
    private String relativeName;

    @Column(name = "relative_relation", length = 60)
    @Schema(description = "Relation with emergency contact", example = "Spouse")
    private String relativeRelation;

    @Column(name = "relative_phone", length = 20)
    @Schema(description = "Emergency contact phone", example = "+919876543212")
    private String relativePhone;

    // Getters and Setters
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
}
