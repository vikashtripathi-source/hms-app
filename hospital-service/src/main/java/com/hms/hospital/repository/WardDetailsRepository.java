package com.hms.hospital.repository;

import com.hms.hospital.entity.WardDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface WardDetailsRepository extends JpaRepository<WardDetails, Long> {

    Optional<WardDetails> findByWardNumber(String wardNumber);

    boolean existsByWardNumber(String wardNumber);

    @Query("SELECT CASE WHEN COUNT(w) > 0 THEN true ELSE false END FROM WardDetails w WHERE w.wardNumber = :wardNumber AND w.id != :id")
    boolean existsByWardNumberAndIdNot(@Param("wardNumber") String wardNumber, @Param("id") Long id);

    @Query("SELECT w FROM WardDetails w WHERE w.wardName ILIKE %:name% OR w.wardNumber ILIKE %:number%")
    List<WardDetails> findByNameOrNumberContaining(@Param("name") String name, @Param("number") String number);

    @Query("SELECT w FROM WardDetails w WHERE w.wardType = :wardType")
    List<WardDetails> findByWardType(@Param("wardType") WardDetails.WardTypeEnum wardType);

    @Query("SELECT w FROM WardDetails w WHERE w.floorNumber = :floorNumber")
    List<WardDetails> findByFloorNumber(@Param("floorNumber") Short floorNumber);

    @Query("SELECT w FROM WardDetails w WHERE w.wing = :wing")
    List<WardDetails> findByWing(@Param("wing") String wing);

    @Query("SELECT w FROM WardDetails w WHERE w.isAc = :isAc")
    List<WardDetails> findByIsAc(@Param("isAc") Boolean isAc);

    @Query("SELECT w FROM WardDetails w WHERE w.hasAttachedBath = :hasAttachedBath")
    List<WardDetails> findByHasAttachedBath(@Param("hasAttachedBath") Boolean hasAttachedBath);

    @Query("SELECT w FROM WardDetails w WHERE w.active = true")
    List<WardDetails> findActiveWards();

    @Query("SELECT w FROM WardDetails w WHERE w.totalBeds BETWEEN :minBeds AND :maxBeds")
    List<WardDetails> findByTotalBedsBetween(@Param("minBeds") Integer minBeds, @Param("maxBeds") Integer maxBeds);

    @Query("SELECT COUNT(w) FROM WardDetails w WHERE w.active = true")
    Long countActiveWards();

    @Query("SELECT SUM(w.totalBeds) FROM WardDetails w WHERE w.active = true")
    Integer getTotalBedCapacity();
}
