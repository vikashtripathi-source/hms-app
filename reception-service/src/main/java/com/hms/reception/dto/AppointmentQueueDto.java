package com.hms.reception.dto;

import com.hms.reception.entity.AppointmentQueue;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Appointment Queue DTO for managing appointment queues")
public class AppointmentQueueDto {

    private Long id;

    @Schema(description = "Queue number", example = "A001")
    private String queueNumber;

    @Schema(description = "Patient ID", example = "123")
    private Long patientId;

    @Schema(description = "Patient name", example = "John Doe")
    private String patientName;

    @Schema(description = "Department ID", example = "1")
    private Long departmentId;

    @Schema(description = "Department name", example = "Cardiology")
    private String departmentName;

    @Schema(description = "Doctor ID", example = "456")
    private Long doctorId;

    @Schema(description = "Doctor name", example = "Dr. Smith")
    private String doctorName;

    @Schema(description = "Appointment type", example = "CONSULTATION")
    private AppointmentQueue.AppointmentType appointmentType;

    @Schema(description = "Priority level", example = "NORMAL")
    private AppointmentQueue.Priority priority;

    @Schema(description = "Queue status", example = "WAITING")
    private AppointmentQueue.QueueStatus status;

    @Schema(description = "Scheduled appointment time", example = "2023-01-02T10:00:00")
    private LocalDateTime scheduledTime;

    @Schema(description = "Patient arrival time", example = "2023-01-02T09:45:00")
    private LocalDateTime arrivalTime;

    @Schema(description = "Appointment start time", example = "2023-01-02T10:05:00")
    private LocalDateTime startTime;

    @Schema(description = "Appointment end time", example = "2023-01-02T10:30:00")
    private LocalDateTime endTime;

    @Schema(description = "Waiting time in minutes", example = "20")
    private Integer waitingTimeMinutes;

    @Schema(description = "Consultation duration in minutes", example = "25")
    private Integer consultationDurationMinutes;

    @Schema(description = "Additional notes", example = "Patient requires special assistance")
    private String notes;

    @Schema(description = "Receptionist ID who registered the appointment", example = "789")
    private Long receptionistId;

    @Schema(description = "Receptionist name", example = "Jane Smith")
    private String receptionistName;

    @Schema(description = "Created by", example = "system")
    private String createdBy;

    @Schema(description = "Created on", example = "2023-01-01T10:00:00")
    private LocalDateTime createdOn;

    @Schema(description = "Modified by", example = "system")
    private String modifiedBy;

    @Schema(description = "Modified on", example = "2023-01-02T10:00:00")
    private LocalDateTime modifiedOn;
}
