package com.hms.notification.entity;

import com.hms.common.entity.BaseEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "notifications", schema = "th_hms_db")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Schema(description = "Notification entity for system notifications")
public class Notification extends BaseEntity {

    @Column(name = "title", nullable = false, length = 200)
    @Schema(description = "Notification title", example = "Appointment Reminder")
    private String title;

    @Column(name = "message", nullable = false, columnDefinition = "TEXT")
    @Schema(description = "Notification message", example = "Your appointment is scheduled for tomorrow at 10:00 AM")
    private String message;

    @Column(name = "type", nullable = false, length = 50)
    @Enumerated(EnumType.STRING)
    @Schema(description = "Notification type", example = "APPOINTMENT")
    private NotificationType type;

    @Column(name = "priority", nullable = false, length = 20)
    @Enumerated(EnumType.STRING)
    @Schema(description = "Notification priority", example = "HIGH")
    private NotificationPriority priority;

    @Column(name = "recipient_id", nullable = false)
    @Schema(description = "Recipient user ID", example = "123")
    private Long recipientId;

    @Column(name = "recipient_type", nullable = false, length = 50)
    @Enumerated(EnumType.STRING)
    @Schema(description = "Recipient type", example = "USER")
    private RecipientType recipientType;

    @Column(name = "channel", nullable = false, length = 50)
    @Enumerated(EnumType.STRING)
    @Schema(description = "Notification channel", example = "EMAIL")
    private NotificationChannel channel;

    @Column(name = "status", nullable = false, length = 20)
    @Enumerated(EnumType.STRING)
    @Schema(description = "Notification status", example = "PENDING")
    private NotificationStatus status = NotificationStatus.PENDING;

    @Column(name = "scheduled_at")
    @Schema(description = "Scheduled delivery time", example = "2023-01-02T10:00:00")
    private LocalDateTime scheduledAt;

    @Column(name = "sent_at")
    @Schema(description = "Actual sent time", example = "2023-01-02T10:05:00")
    private LocalDateTime sentAt;

    @Column(name = "read_at")
    @Schema(description = "Read time", example = "2023-01-02T10:10:00")
    private LocalDateTime readAt;

    @Column(name = "retry_count")
    @Schema(description = "Number of retry attempts", example = "0")
    private Integer retryCount = 0;

    @Column(name = "max_retries")
    @Schema(description = "Maximum retry attempts", example = "3")
    private Integer maxRetries = 3;

    @Column(name = "error_message", columnDefinition = "TEXT")
    @Schema(description = "Error message if delivery failed", example = "SMTP server unavailable")
    private String errorMessage;

    @Column(name = "reference_id", length = 100)
    @Schema(description = "Reference ID for related entity", example = "APT123456")
    private String referenceId;

    @Column(name = "reference_type", length = 50)
    @Schema(description = "Reference entity type", example = "APPOINTMENT")
    private String referenceType;

    public enum NotificationType {
        APPOINTMENT, MEDICATION, TEST_RESULT, BILLING, SYSTEM, SECURITY, MARKETING, REMINDER, ALERT
    }

    public enum NotificationPriority {
        LOW, MEDIUM, HIGH, URGENT, CRITICAL
    }

    public enum RecipientType {
        USER, PATIENT, DOCTOR, STAFF, ADMIN, ALL
    }

    public enum NotificationChannel {
        EMAIL, SMS, PUSH, IN_APP, WEBHOOK
    }

    public enum NotificationStatus {
        PENDING, SENT, DELIVERED, READ, FAILED, CANCELLED
    }
}
