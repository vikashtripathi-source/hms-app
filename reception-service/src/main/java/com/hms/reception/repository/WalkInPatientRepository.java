package com.hms.reception.repository;

import com.hms.reception.entity.WalkInPatient;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface WalkInPatientRepository extends JpaRepository<WalkInPatient, Long> {

    Optional<WalkInPatient> findByWalkInNumber(String walkInNumber);

    boolean existsByWalkInNumber(String walkInNumber);

    List<WalkInPatient> findByPatientId(Long patientId);

    Page<WalkInPatient> findByPatientId(Long patientId, Pageable pageable);

    List<WalkInPatient> findByPhoneNumber(String phoneNumber);

    List<WalkInPatient> findByStatus(WalkInPatient.WalkInStatus status);

    List<WalkInPatient> findBySeverity(WalkInPatient.Severity severity);

    List<WalkInPatient> findByPreferredDepartmentId(Long departmentId);

    List<WalkInPatient> findByPreferredDoctorId(Long doctorId);

    List<WalkInPatient> findByIsNewPatient(Boolean isNewPatient);

    @Query("SELECT w FROM WalkInPatient w WHERE w.arrivalTime BETWEEN :startTime AND :endTime")
    List<WalkInPatient> findByArrivalTimeBetween(@Param("startTime") LocalDateTime startTime, @Param("endTime") LocalDateTime endTime);

    @Query("SELECT w FROM WalkInPatient w WHERE w.arrivalTime >= :startDate AND w.arrivalTime < :endDate ORDER BY w.arrivalTime DESC")
    List<WalkInPatient> findByArrivalDate(@Param("startDate") LocalDateTime startDate, @Param("endDate") LocalDateTime endDate);

    @Query("SELECT w FROM WalkInPatient w WHERE w.firstName ILIKE %:firstName% OR w.lastName ILIKE %:lastName% OR w.walkInNumber ILIKE %:walkInNumber%")
    List<WalkInPatient> findByNameOrWalkInNumberContaining(@Param("firstName") String firstName, @Param("lastName") String lastName, @Param("walkInNumber") String walkInNumber);

    @Query("SELECT w FROM WalkInPatient w WHERE w.status = 'WAITING' ORDER BY w.severity DESC, w.arrivalTime ASC")
    List<WalkInPatient> findWaitingQueueOrderBySeverityAndArrival();

    @Query("SELECT w FROM WalkInPatient w WHERE w.status = 'WAITING' AND w.preferredDepartmentId = :departmentId ORDER BY w.severity DESC, w.arrivalTime ASC")
    List<WalkInPatient> findWaitingByDepartmentOrderBySeverity(@Param("departmentId") Long departmentId);

    @Query("SELECT w FROM WalkInPatient w WHERE w.status = 'WAITING' AND w.preferredDoctorId = :doctorId ORDER BY w.severity DESC, w.arrivalTime ASC")
    List<WalkInPatient> findWaitingByDoctorOrderBySeverity(@Param("doctorId") Long doctorId);

    @Query("SELECT COUNT(w) FROM WalkInPatient w WHERE w.status = :status")
    Long countByStatus(@Param("status") WalkInPatient.WalkInStatus status);

    @Query("SELECT COUNT(w) FROM WalkInPatient w WHERE w.status = 'WAITING'")
    Long countWaitingPatients();

    @Query("SELECT COUNT(w) FROM WalkInPatient w WHERE w.status = 'WAITING' AND w.preferredDepartmentId = :departmentId")
    Long countWaitingByDepartment(@Param("departmentId") Long departmentId);

    @Query("SELECT COUNT(w) FROM WalkInPatient w WHERE w.status = 'WAITING' AND w.preferredDoctorId = :doctorId")
    Long countWaitingByDoctor(@Param("doctorId") Long doctorId);

    @Query("SELECT AVG(w.actualWaitTimeMinutes) FROM WalkInPatient w WHERE w.status = 'COMPLETED' AND w.actualWaitTimeMinutes IS NOT NULL")
    Double getAverageActualWaitTime();

    @Query("SELECT AVG(w.estimatedWaitTimeMinutes) FROM WalkInPatient w WHERE w.estimatedWaitTimeMinutes IS NOT NULL")
    Double getAverageEstimatedWaitTime();

    @Query("SELECT w FROM WalkInPatient w WHERE w.chiefComplaint ILIKE %:complaint% OR w.symptoms ILIKE %:symptoms%")
    List<WalkInPatient> findByChiefComplaintOrSymptomsContaining(@Param("complaint") String complaint, @Param("symptoms") String symptoms);

    @Query("SELECT w FROM WalkInPatient w WHERE w.dateOfBirth = :dateOfBirth")
    List<WalkInPatient> findByDateOfBirth(@Param("dateOfBirth") LocalDate dateOfBirth);

    @Query("SELECT w FROM WalkInPatient w WHERE w.receptionistId = :receptionistId ORDER BY w.createdOn DESC")
    List<WalkInPatient> findByReceptionistId(@Param("receptionistId") Long receptionistId);

    @Query("SELECT w FROM WalkInPatient w WHERE w.isNewPatient = true AND w.status = 'COMPLETED'")
    List<WalkInPatient> findNewPatientsCompleted();

    @Query("SELECT w FROM WalkInPatient w WHERE w.status = 'WAITING' AND w.arrivalTime < :threshold ORDER BY w.severity DESC, w.arrivalTime ASC")
    List<WalkInPatient> findLongWaitingPatients(@Param("threshold") LocalDateTime threshold);

    @Query("SELECT COUNT(w) FROM WalkInPatient w WHERE w.arrivalTime >= :startDate AND w.arrivalTime < :endDate")
    Long countByArrivalDateRange(@Param("startDate") LocalDateTime startDate, @Param("endDate") LocalDateTime endDate);

    @Query("SELECT COUNT(w) FROM WalkInPatient w WHERE w.isNewPatient = true AND w.arrivalTime >= :startDate AND w.arrivalTime < :endDate")
    Long countNewPatientsByDateRange(@Param("startDate") LocalDateTime startDate, @Param("endDate") LocalDateTime endDate);
}
