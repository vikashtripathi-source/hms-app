package com.hms.ipd.repository;

import com.hms.ipd.entity.IpdAdmissionDetails;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface IpdAdmissionDetailsRepository extends JpaRepository<IpdAdmissionDetails, Long> {

    Optional<IpdAdmissionDetails> findByAdmissionNo(String admissionNo);

    boolean existsByAdmissionNo(String admissionNo);

    List<IpdAdmissionDetails> findByPatientId(Integer patientId);

    List<IpdAdmissionDetails> findByAdmittingDoctorId(Integer admittingDoctorId);

    List<IpdAdmissionDetails> findByDepartmentId(Integer departmentId);

    List<IpdAdmissionDetails> findByBedId(Integer bedId);

    List<IpdAdmissionDetails> findByWardId(Integer wardId);

    List<IpdAdmissionDetails> findByIpdStatus(String ipdStatus);

    List<IpdAdmissionDetails> findByAdmissionDateBetween(LocalDateTime startDate, LocalDateTime endDate);

    List<IpdAdmissionDetails> findByDischargeDateBetween(LocalDateTime startDate, LocalDateTime endDate);

    @Query("SELECT i FROM IpdAdmissionDetails i WHERE " +
           "(:admissionNo IS NULL OR i.admissionNo LIKE CONCAT('%', :admissionNo, '%')) AND " +
           "(:patientId IS NULL OR i.patientId = :patientId) AND " +
           "(:admittingDoctorId IS NULL OR i.admittingDoctorId = :admittingDoctorId) AND " +
           "(:departmentId IS NULL OR i.departmentId = :departmentId) AND " +
           "(:bedId IS NULL OR i.bedId = :bedId) AND " +
           "(:wardId IS NULL OR i.wardId = :wardId) AND " +
           "(:ipdStatus IS NULL OR i.ipdStatus = :ipdStatus) AND " +
           "(:admissionDateFrom IS NULL OR i.admissionDate >= :admissionDateFrom) AND " +
           "(:admissionDateTo IS NULL OR i.admissionDate <= :admissionDateTo) AND " +
           "(:dischargeDateFrom IS NULL OR i.dischargeDate >= :dischargeDateFrom) AND " +
           "(:dischargeDateTo IS NULL OR i.dischargeDate <= :dischargeDateTo)")
    Page<IpdAdmissionDetails> searchAdmissions(@Param("admissionNo") String admissionNo,
                                            @Param("patientId") Integer patientId,
                                            @Param("admittingDoctorId") Integer admittingDoctorId,
                                            @Param("departmentId") Integer departmentId,
                                            @Param("bedId") Integer bedId,
                                            @Param("wardId") Integer wardId,
                                            @Param("ipdStatus") String ipdStatus,
                                            @Param("admissionDateFrom") LocalDateTime admissionDateFrom,
                                            @Param("admissionDateTo") LocalDateTime admissionDateTo,
                                            @Param("dischargeDateFrom") LocalDateTime dischargeDateFrom,
                                            @Param("dischargeDateTo") LocalDateTime dischargeDateTo,
                                            Pageable pageable);

    @Query("SELECT COUNT(i) FROM IpdAdmissionDetails i WHERE " +
           "i.admissionDate BETWEEN :startDate AND :endDate")
    long countByAdmissionDateRange(@Param("startDate") LocalDateTime startDate,
                                  @Param("endDate") LocalDateTime endDate);

    @Query("SELECT COUNT(i) FROM IpdAdmissionDetails i WHERE " +
           "i.ipdStatus = :status")
    long countByIpdStatus(@Param("status") String status);

    @Query("SELECT COUNT(i) FROM IpdAdmissionDetails i WHERE " +
           "i.bedId = :bedId AND i.ipdStatus = 'Admitted'")
    long countCurrentOccupancyByBed(@Param("bedId") Integer bedId);

    @Query("SELECT COUNT(i) FROM IpdAdmissionDetails i WHERE " +
           "i.wardId = :wardId AND i.ipdStatus = 'Admitted'")
    long countCurrentOccupancyByWard(@Param("wardId") Integer wardId);

    @Query("SELECT i FROM IpdAdmissionDetails i WHERE " +
           "i.ipdStatus = 'Admitted' AND " +
           "i.admissionDate < :cutoffDate")
    List<IpdAdmissionDetails> findLongStayPatients(@Param("cutoffDate") LocalDateTime cutoffDate);

    @Query("SELECT i.admittingDoctorId, COUNT(i), AVG(TIMESTAMPDIFF(HOUR, i.admissionDate, i.dischargeDate)) " +
           "FROM IpdAdmissionDetails i WHERE " +
           "i.admissionDate BETWEEN :startDate AND :endDate AND " +
           "i.dischargeDate IS NOT NULL " +
           "GROUP BY i.admittingDoctorId")
    List<Object[]> getDoctorWiseStatistics(@Param("startDate") LocalDateTime startDate,
                                         @Param("endDate") LocalDateTime endDate);

    @Query("SELECT i.departmentId, COUNT(i), AVG(TIMESTAMPDIFF(HOUR, i.admissionDate, i.dischargeDate)) " +
           "FROM IpdAdmissionDetails i WHERE " +
           "i.admissionDate BETWEEN :startDate AND :endDate AND " +
           "i.dischargeDate IS NOT NULL " +
           "GROUP BY i.departmentId")
    List<Object[]> getDepartmentWiseStatistics(@Param("startDate") LocalDateTime startDate,
                                             @Param("endDate") LocalDateTime endDate);

    @Query("SELECT i FROM IpdAdmissionDetails i WHERE " +
           "LOWER(i.admissionNo) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
           "CAST(i.patientId AS STRING) LIKE CONCAT('%', :searchTerm, '%')")
    List<IpdAdmissionDetails> quickSearch(@Param("searchTerm") String searchTerm);

    @Query("SELECT i FROM IpdAdmissionDetails i WHERE " +
           "i.ipdStatus = 'Admitted' AND " +
           "i.dischargeDate IS NULL AND " +
           "i.admissionDate <= :cutoffDate")
    List<IpdAdmissionDetails> findDischargeablePatients(@Param("cutoffDate") LocalDateTime cutoffDate);
}
