package com.hms.patient.repository;

import com.hms.patient.entity.Patient;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {

    Optional<Patient> findByUhid(String uhid);

    boolean existsByUhid(String uhid);

    Optional<Patient> findByPhonePrimary(String phonePrimary);

    Optional<Patient> findByEmail(String email);

    @Query("SELECT p FROM Patient p WHERE " +
           "(:firstName IS NULL OR LOWER(p.firstName) LIKE LOWER(CONCAT('%', :firstName, '%'))) AND " +
           "(:lastName IS NULL OR LOWER(p.lastName) LIKE LOWER(CONCAT('%', :lastName, '%'))) AND " +
           "(:phone IS NULL OR p.phonePrimary = :phone OR p.phoneSecondary = :phone) AND " +
           "(:email IS NULL OR LOWER(p.email) LIKE LOWER(CONCAT('%', :email, '%')))")
    Page<Patient> searchPatients(@Param("firstName") String firstName,
                                @Param("lastName") String lastName,
                                @Param("phone") String phone,
                                @Param("email") String email,
                                Pageable pageable);

    @Query("SELECT p FROM Patient p WHERE " +
           "p.dateOfBirth BETWEEN :startDate AND :endDate AND " +
           "(:gender IS NULL OR p.gender = :gender)")
    List<Patient> findPatientsByDateOfBirthRange(@Param("startDate") java.time.LocalDate startDate,
                                                 @Param("endDate") java.time.LocalDate endDate,
                                                 @Param("gender") com.hms.common.enums.GenderEnum gender);

    @Query("SELECT p FROM Patient p WHERE " +
           "p.bloodGroup = :bloodGroup AND " +
           "p.active = true")
    List<Patient> findPatientsByBloodGroup(@Param("bloodGroup") com.hms.common.enums.BloodGroupEnum bloodGroup);

    @Query("SELECT COUNT(p) FROM Patient p WHERE p.active = true")
    long countActivePatients();

    @Query("SELECT p FROM Patient p WHERE " +
           "LOWER(p.firstName) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
           "LOWER(p.lastName) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
           "p.uhid LIKE CONCAT('%', :searchTerm, '%') OR " +
           "p.phonePrimary LIKE CONCAT('%', :searchTerm, '%')")
    List<Patient> quickSearch(@Param("searchTerm") String searchTerm);
}
