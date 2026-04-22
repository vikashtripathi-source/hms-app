package com.hms.reception.entity;

import com.hms.common.entity.BaseEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.time.LocalDateTime;

@Entity
@Table(name = "appointment_queue", schema = "th_hms_db")
@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Schema(description = "Appointment Queue entity for managing patient appointments")
public class AppointmentQueue extends BaseEntity {

    @Column(name = "queue_number", nullable = false)
    @Schema(description = "Queue number", example = "A001")
    private String queueNumber;

    @Column(name = "patient_id", nullable = false)
    @Schema(description = "Patient ID", example = "123")
    private Long patientId;

    @Column(name = "patient_name", nullable = false, length = 200)
    @Schema(description = "Patient name", example = "John Doe")
    private String patientName;

    @Column(name = "department_id", nullable = false)
    @Schema(description = "Department ID", example = "1")
    private Long departmentId;

    @Column(name = "department_name", nullable = false, length = 150)
    @Schema(description = "Department name", example = "Cardiology")
    private String departmentName;

    @Column(name = "doctor_id")
    @Schema(description = "Doctor ID", example = "456")
    private Long doctorId;

    @Column(name = "doctor_name", length = 200)
    @Schema(description = "Doctor name", example = "Dr. Smith")
    private String doctorName;

    @Column(name = "appointment_type", nullable = false, length = 50)
    @Enumerated(EnumType.STRING)
    @Schema(description = "Appointment type", example = "CONSULTATION")
    private AppointmentType appointmentType;

    @Column(name = "priority", nullable = false, length = 20)
    @Enumerated(EnumType.STRING)
    @Schema(description = "Priority level", example = "NORMAL")
    private Priority priority;

    @Column(name = "status", nullable = false, length = 20)
    @Enumerated(EnumType.STRING)
    @Schema(description = "Queue status", example = "WAITING")
    private QueueStatus status = QueueStatus.WAITING;

    @Column(name = "scheduled_time")
    @Schema(description = "Scheduled appointment time", example = "2023-01-02T10:00:00")
    private LocalDateTime scheduledTime;

    @Column(name = "arrival_time")
    @Schema(description = "Patient arrival time", example = "2023-01-02T09:45:00")
    private LocalDateTime arrivalTime;

    @Column(name = "start_time")
    @Schema(description = "Appointment start time", example = "2023-01-02T10:05:00")
    private LocalDateTime startTime;

    @Column(name = "end_time")
    @Schema(description = "Appointment end time", example = "2023-01-02T10:30:00")
    private LocalDateTime endTime;

    @Column(name = "waiting_time_minutes")
    @Schema(description = "Waiting time in minutes", example = "20")
    private Integer waitingTimeMinutes;

    @Column(name = "consultation_duration_minutes")
    @Schema(description = "Consultation duration in minutes", example = "25")
    private Integer consultationDurationMinutes;

    @Column(name = "notes", columnDefinition = "TEXT")
    @Schema(description = "Additional notes", example = "Patient requires special assistance")
    private String notes;

    @Column(name = "receptionist_id")
    @Schema(description = "Receptionist ID who registered the appointment", example = "789")
    private Long receptionistId;

    @Column(name = "receptionist_name", length = 200)
    @Schema(description = "Receptionist name", example = "Jane Smith")
    private String receptionistName;

    public enum AppointmentType {
        CONSULTATION, FOLLOW_UP, EMERGENCY, VACCINATION, TEST_RESULT, PROCEDURE, CHECKUP
    }

    public enum Priority {
        LOW, NORMAL, HIGH, URGENT, CRITICAL
    }

    public enum QueueStatus {
        WAITING, IN_PROGRESS, COMPLETED, CANCELLED, NO_SHOW, RESCHEDULED
    }
}
