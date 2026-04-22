package com.hms.staff.repository;

import com.hms.staff.entity.StaffProfessionalDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StaffProfessionalDetailsRepository extends JpaRepository<StaffProfessionalDetails, Long> {

    Optional<StaffProfessionalDetails> findByStaffId(Integer staffId);

    List<StaffProfessionalDetails> findBySpecialisationContainingIgnoreCase(String specialisation);

    List<StaffProfessionalDetails> findByMedicalCouncilNameContainingIgnoreCase(String medicalCouncilName);

    @Query("SELECT spd FROM StaffProfessionalDetails spd WHERE " +
           "spd.registrationValidUntil < :currentDate")
    List<StaffProfessionalDetails> findExpiredRegistrations(@Param("currentDate") java.time.LocalDate currentDate);

    @Query("SELECT spd FROM StaffProfessionalDetails spd WHERE " +
           "spd.totalExperienceYears >= :minExperience")
    List<StaffProfessionalDetails> findStaffByMinimumExperience(@Param("minExperience") java.math.BigDecimal minExperience);

    @Query("SELECT spd FROM StaffProfessionalDetails spd WHERE " +
           "spd.primaryQualification = :qualification")
    List<StaffProfessionalDetails> findByPrimaryQualification(@Param("qualification") String qualification);

    boolean existsByRegistrationNumber(String registrationNumber);
}
