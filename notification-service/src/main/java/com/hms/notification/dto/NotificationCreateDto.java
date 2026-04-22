package com.hms.notification.dto;

import com.hms.notification.entity.Notification;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Notification Create DTO for creating new notifications")
public class NotificationCreateDto {

    @NotBlank(message = "Title is required")
    @Size(max = 200, message = "Title must not exceed 200 characters")
    @Schema(description = "Notification title", example = "Appointment Reminder", required = true)
    private String title;

    @NotBlank(message = "Message is required")
    @Schema(description = "Notification message", example = "Your appointment is scheduled for tomorrow at 10:00 AM", required = true)
    private String message;

    @Schema(description = "Notification type", example = "APPOINTMENT")
    private Notification.NotificationType type;

    @Schema(description = "Notification priority", example = "HIGH")
    private Notification.NotificationPriority priority = Notification.NotificationPriority.MEDIUM;

    @NotNull(message = "Recipient ID is required")
    @Schema(description = "Recipient user ID", example = "123", required = true)
    private Long recipientId;

    @Schema(description = "Recipient type", example = "USER")
    private Notification.RecipientType recipientType = Notification.RecipientType.USER;

    @Schema(description = "Notification channel", example = "EMAIL")
    private Notification.NotificationChannel channel = Notification.NotificationChannel.EMAIL;

    @Schema(description = "Scheduled delivery time", example = "2023-01-02T10:00:00")
    private LocalDateTime scheduledAt;

    @Schema(description = "Maximum retry attempts", example = "3")
    private Integer maxRetries = 3;

    @Schema(description = "Reference ID for related entity", example = "APT123456")
    private String referenceId;

    @Schema(description = "Reference entity type", example = "APPOINTMENT")
    private String referenceType;
}
