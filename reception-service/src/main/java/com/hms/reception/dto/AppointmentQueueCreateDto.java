package com.hms.reception.dto;

import com.hms.reception.entity.AppointmentQueue;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Appointment Queue Create DTO for creating new appointment queue entries")
public class AppointmentQueueCreateDto {

    @NotNull(message = "Patient ID is required")
    @Schema(description = "Patient ID", example = "123", required = true)
    private Long patientId;

    @NotBlank(message = "Patient name is required")
    @Schema(description = "Patient name", example = "John Doe", required = true)
    private String patientName;

    @NotNull(message = "Department ID is required")
    @Schema(description = "Department ID", example = "1", required = true)
    private Long departmentId;

    @NotBlank(message = "Department name is required")
    @Schema(description = "Department name", example = "Cardiology", required = true)
    private String departmentName;

    @Schema(description = "Doctor ID", example = "456")
    private Long doctorId;

    @Schema(description = "Doctor name", example = "Dr. Smith")
    private String doctorName;

    @Schema(description = "Appointment type", example = "CONSULTATION")
    private AppointmentQueue.AppointmentType appointmentType = AppointmentQueue.AppointmentType.CONSULTATION;

    @Schema(description = "Priority level", example = "NORMAL")
    private AppointmentQueue.Priority priority = AppointmentQueue.Priority.NORMAL;

    @Schema(description = "Scheduled appointment time", example = "2023-01-02T10:00:00")
    private LocalDateTime scheduledTime;

    @Schema(description = "Additional notes", example = "Patient requires special assistance")
    private String notes;

    @Schema(description = "Receptionist ID who registered the appointment", example = "789")
    private Long receptionistId;

    @Schema(description = "Receptionist name", example = "Jane Smith")
    private String receptionistName;
}
