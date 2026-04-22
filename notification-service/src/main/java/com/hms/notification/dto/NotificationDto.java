package com.hms.notification.dto;

import com.hms.notification.entity.Notification;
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
@Schema(description = "Notification DTO for notification management")
public class NotificationDto {

    private Long id;

    @Schema(description = "Notification title", example = "Appointment Reminder")
    private String title;

    @Schema(description = "Notification message", example = "Your appointment is scheduled for tomorrow at 10:00 AM")
    private String message;

    @Schema(description = "Notification type", example = "APPOINTMENT")
    private Notification.NotificationType type;

    @Schema(description = "Notification priority", example = "HIGH")
    private Notification.NotificationPriority priority;

    @Schema(description = "Recipient user ID", example = "123")
    private Long recipientId;

    @Schema(description = "Recipient type", example = "USER")
    private Notification.RecipientType recipientType;

    @Schema(description = "Notification channel", example = "EMAIL")
    private Notification.NotificationChannel channel;

    @Schema(description = "Notification status", example = "PENDING")
    private Notification.NotificationStatus status;

    @Schema(description = "Scheduled delivery time", example = "2023-01-02T10:00:00")
    private LocalDateTime scheduledAt;

    @Schema(description = "Actual sent time", example = "2023-01-02T10:05:00")
    private LocalDateTime sentAt;

    @Schema(description = "Read time", example = "2023-01-02T10:10:00")
    private LocalDateTime readAt;

    @Schema(description = "Number of retry attempts", example = "0")
    private Integer retryCount;

    @Schema(description = "Maximum retry attempts", example = "3")
    private Integer maxRetries;

    @Schema(description = "Error message if delivery failed", example = "SMTP server unavailable")
    private String errorMessage;

    @Schema(description = "Reference ID for related entity", example = "APT123456")
    private String referenceId;

    @Schema(description = "Reference entity type", example = "APPOINTMENT")
    private String referenceType;

    @Schema(description = "Created by", example = "system")
    private String createdBy;

    @Schema(description = "Created on", example = "2023-01-01T10:00:00")
    private LocalDateTime createdOn;

    @Schema(description = "Modified by", example = "system")
    private String modifiedBy;

    @Schema(description = "Modified on", example = "2023-01-02T10:00:00")
    private LocalDateTime modifiedOn;
}
