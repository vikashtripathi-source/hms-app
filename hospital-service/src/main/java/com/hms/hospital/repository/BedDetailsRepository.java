package com.hms.hospital.repository;

import com.hms.hospital.entity.BedDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BedDetailsRepository extends JpaRepository<BedDetails, Long> {

    Optional<BedDetails> findByBedNumber(String bedNumber);

    @Query("SELECT b FROM BedDetails b WHERE b.wardRoomId = :wardRoomId AND b.bedNumber = :bedNumber")
    Optional<BedDetails> findByWardRoomIdAndBedNumber(@Param("wardRoomId") Integer wardRoomId, @Param("bedNumber") String bedNumber);

    boolean existsByBedNumber(String bedNumber);

    @Query("SELECT CASE WHEN COUNT(b) > 0 THEN true ELSE false END FROM BedDetails b WHERE b.wardRoomId = :wardRoomId AND b.bedNumber = :bedNumber AND b.id != :id")
    boolean existsByWardRoomIdAndBedNumberAndIdNot(@Param("wardRoomId") Integer wardRoomId, @Param("bedNumber") String bedNumber, @Param("id") Long id);

    @Query("SELECT b FROM BedDetails b WHERE b.bedNumber ILIKE %:bedNumber%")
    List<BedDetails> findByBedNumberContaining(@Param("bedNumber") String bedNumber);

    @Query("SELECT b FROM BedDetails b WHERE b.wardRoomId = :wardRoomId")
    List<BedDetails> findByWardRoomId(@Param("wardRoomId") Integer wardRoomId);

    @Query("SELECT b FROM BedDetails b WHERE b.bedStatus = :bedStatus")
    List<BedDetails> findByBedStatus(@Param("bedStatus") BedDetails.BedStatusEnum bedStatus);

    @Query("SELECT b FROM BedDetails b WHERE b.wardRoomId = :wardRoomId AND b.bedStatus = :bedStatus")
    List<BedDetails> findByWardRoomIdAndBedStatus(@Param("wardRoomId") Integer wardRoomId, @Param("bedStatus") BedDetails.BedStatusEnum bedStatus);

    @Query("SELECT b FROM BedDetails b WHERE b.isActive = true")
    List<BedDetails> findActiveBeds();

    @Query("SELECT b FROM BedDetails b WHERE b.wardRoomId = :wardRoomId AND b.isActive = true")
    List<BedDetails> findActiveBedsByWardRoomId(@Param("wardRoomId") Integer wardRoomId);

    @Query("SELECT b FROM BedDetails b WHERE b.bedStatus = :bedStatus AND b.isActive = true")
    List<BedDetails> findActiveBedsByStatus(@Param("bedStatus") BedDetails.BedStatusEnum bedStatus);

    @Query("SELECT COUNT(b) FROM BedDetails b WHERE b.isActive = true")
    Long countActiveBeds();

    @Query("SELECT COUNT(b) FROM BedDetails b WHERE b.bedStatus = :bedStatus AND b.isActive = true")
    Long countActiveBedsByStatus(@Param("bedStatus") BedDetails.BedStatusEnum bedStatus);

    @Query("SELECT COUNT(b) FROM BedDetails b WHERE b.wardRoomId = :wardRoomId AND b.isActive = true")
    Long countActiveBedsByWardRoomId(@Param("wardRoomId") Integer wardRoomId);

    @Query("SELECT COUNT(b) FROM BedDetails b WHERE b.wardRoomId = :wardRoomId AND b.bedStatus = :bedStatus AND b.isActive = true")
    Long countActiveBedsByWardRoomIdAndStatus(@Param("wardRoomId") Integer wardRoomId, @Param("bedStatus") BedDetails.BedStatusEnum bedStatus);
}
