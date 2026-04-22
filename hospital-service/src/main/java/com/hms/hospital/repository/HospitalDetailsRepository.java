package com.hms.hospital.repository;

import com.hms.hospital.entity.HospitalDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface HospitalDetailsRepository extends JpaRepository<HospitalDetails, Long> {

    Optional<HospitalDetails> findByHuid(String huid);

    Optional<HospitalDetails> findByHospitalName(String hospitalName);

    boolean existsByHuid(String huid);

    boolean existsByHospitalName(String hospitalName);

    @Query("SELECT CASE WHEN COUNT(h) > 0 THEN true ELSE false END FROM HospitalDetails h WHERE h.huid = :huid AND h.id != :id")
    boolean existsByHuidAndIdNot(@Param("huid") String huid, @Param("id") Long id);

    @Query("SELECT CASE WHEN COUNT(h) > 0 THEN true ELSE false END FROM HospitalDetails h WHERE h.hospitalName = :name AND h.id != :id")
    boolean existsByHospitalNameAndIdNot(@Param("name") String hospitalName, @Param("id") Long id);

    @Query("SELECT h FROM HospitalDetails h WHERE h.hospitalName ILIKE %:name% OR h.shortName ILIKE %:shortName%")
    java.util.List<HospitalDetails> findByNameOrShortNameContaining(@Param("name") String name, @Param("shortName") String shortName);

    @Query("SELECT h FROM HospitalDetails h WHERE h.active = true")
    java.util.List<HospitalDetails> findActiveHospitals();

    @Query("SELECT h FROM HospitalDetails h WHERE h.establishedYear = :year")
    java.util.List<HospitalDetails> findByEstablishedYear(@Param("year") Integer year);
}
