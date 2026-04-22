package com.hms.reception.repository;

import com.hms.reception.entity.AppointmentQueue;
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
public interface AppointmentQueueRepository extends JpaRepository<AppointmentQueue, Long> {

    Optional<AppointmentQueue> findByQueueNumber(String queueNumber);

    boolean existsByQueueNumber(String queueNumber);

    List<AppointmentQueue> findByPatientId(Long patientId);

    Page<AppointmentQueue> findByPatientId(Long patientId, Pageable pageable);

    List<AppointmentQueue> findByDepartmentId(Long departmentId);

    List<AppointmentQueue> findByDoctorId(Long doctorId);

    List<AppointmentQueue> findByStatus(AppointmentQueue.QueueStatus status);

    List<AppointmentQueue> findByPriority(AppointmentQueue.Priority priority);

    List<AppointmentQueue> findByAppointmentType(AppointmentQueue.AppointmentType appointmentType);

    @Query("SELECT a FROM AppointmentQueue a WHERE a.scheduledTime BETWEEN :startTime AND :endTime")
    List<AppointmentQueue> findByScheduledTimeBetween(@Param("startTime") LocalDateTime startTime, @Param("endTime") LocalDateTime endTime);

    @Query("SELECT a FROM AppointmentQueue a WHERE a.arrivalTime BETWEEN :startTime AND :endTime")
    List<AppointmentQueue> findByArrivalTimeBetween(@Param("startTime") LocalDateTime startTime, @Param("endTime") LocalDateTime endTime);

    @Query("SELECT a FROM AppointmentQueue a WHERE a.departmentId = :departmentId AND a.status = :status ORDER BY a.scheduledTime ASC")
    List<AppointmentQueue> findByDepartmentAndStatusOrderByScheduledTime(@Param("departmentId") Long departmentId, @Param("status") AppointmentQueue.QueueStatus status);

    @Query("SELECT a FROM AppointmentQueue a WHERE a.doctorId = :doctorId AND a.status = :status ORDER BY a.scheduledTime ASC")
    List<AppointmentQueue> findByDoctorAndStatusOrderByScheduledTime(@Param("doctorId") Long doctorId, @Param("status") AppointmentQueue.QueueStatus status);

    @Query("SELECT a FROM AppointmentQueue a WHERE a.patientName ILIKE %:patientName% OR a.queueNumber ILIKE %:queueNumber%")
    List<AppointmentQueue> findByPatientNameOrQueueNumberContaining(@Param("patientName") String patientName, @Param("queueNumber") String queueNumber);

    @Query("SELECT a FROM AppointmentQueue a WHERE a.status = 'WAITING' ORDER BY a.priority DESC, a.scheduledTime ASC")
    List<AppointmentQueue> findWaitingQueueOrderByPriorityAndTime();

    @Query("SELECT a FROM AppointmentQueue a WHERE a.status = 'WAITING' AND a.scheduledTime <= :now ORDER BY a.priority DESC, a.scheduledTime ASC")
    List<AppointmentQueue> findOverdueWaitingAppointments(@Param("now") LocalDateTime now);

    @Query("SELECT COUNT(a) FROM AppointmentQueue a WHERE a.departmentId = :departmentId AND a.status = 'WAITING'")
    Long countWaitingByDepartment(@Param("departmentId") Long departmentId);

    @Query("SELECT COUNT(a) FROM AppointmentQueue a WHERE a.doctorId = :doctorId AND a.status = 'WAITING'")
    Long countWaitingByDoctor(@Param("doctorId") Long doctorId);

    @Query("SELECT COUNT(a) FROM AppointmentQueue a WHERE a.status = :status")
    Long countByStatus(@Param("status") AppointmentQueue.QueueStatus status);

    @Query("SELECT AVG(a.waitingTimeMinutes) FROM AppointmentQueue a WHERE a.status = 'COMPLETED' AND a.waitingTimeMinutes IS NOT NULL")
    Double getAverageWaitingTime();

    @Query("SELECT AVG(a.consultationDurationMinutes) FROM AppointmentQueue a WHERE a.status = 'COMPLETED' AND a.consultationDurationMinutes IS NOT NULL")
    Double getAverageConsultationDuration();

    @Query("SELECT a FROM AppointmentQueue a WHERE a.arrivalTime >= :startDate AND a.arrivalTime <= :endDate ORDER BY a.arrivalTime DESC")
    List<AppointmentQueue> findByArrivalDateRange(@Param("startDate") LocalDateTime startDate, @Param("endDate") LocalDateTime endDate);

    @Query("SELECT a FROM AppointmentQueue a WHERE a.receptionistId = :receptionistId ORDER BY a.createdOn DESC")
    List<AppointmentQueue> findByReceptionistId(@Param("receptionistId") Long receptionistId);

    @Query("SELECT a FROM AppointmentQueue a WHERE a.status IN ('WAITING', 'IN_PROGRESS') AND a.scheduledTime < :now ORDER BY a.scheduledTime ASC")
    List<AppointmentQueue> findActiveAppointmentsBeforeTime(@Param("now") LocalDateTime now);
}
