package com.hms.common.exception;

/**
 * Exception thrown for notification-related errors in HMS.
 * This includes email sending failures, SMS delivery issues, and notification system errors.
 * 
 * @author HMS Development Team
 * @version 1.0
 * @since 1.0
 */
public class NotificationException extends HMSException {

    // Error codes for notification exceptions
    public static final String EMAIL_SEND_FAILED = "NOTIF_001";
    public static final String SMS_SEND_FAILED = "NOTIF_002";
    public static final String PUSH_NOTIFICATION_FAILED = "NOTIF_003";
    public static final String TEMPLATE_NOT_FOUND = "NOTIF_004";
    public static final String RECIPIENT_NOT_FOUND = "NOTIF_005";
    public static final String NOTIFICATION_LIMIT_EXCEEDED = "NOTIF_006";
    public static final String INVALID_RECIPIENT = "NOTIF_007";
    public static final String NOTIFICATION_EXPIRED = "NOTIF_008";
    public static final String DELIVERY_FAILED = "NOTIF_009";
    public static final String UNSUPPORTED_CHANNEL = "NOTIF_010";

    /**
     * Constructs a new notification exception.
     *
     * @param errorCode the specific notification error code
     * @param userMessage the user-friendly message
     * @param message the detailed message for logging
     * @param parameters parameters for message formatting
     */
    public NotificationException(String errorCode, String userMessage, String message, Object... parameters) {
        super(message, errorCode, userMessage, parameters);
    }

    /**
     * Constructs a new notification exception with cause.
     *
     * @param errorCode the specific notification error code
     * @param userMessage the user-friendly message
     * @param message the detailed message for logging
     * @param cause the cause of this exception
     * @param parameters parameters for message formatting
     */
    public NotificationException(String errorCode, String userMessage, String message, Throwable cause, Object... parameters) {
        super(message, errorCode, userMessage, cause, parameters);
    }

    /**
     * Creates an exception for email send failure.
     *
     * @param recipient the email recipient
     * @param error the error details
     * @return the notification exception
     */
    public static NotificationException emailSendFailed(String recipient, String error) {
        return new NotificationException(
            EMAIL_SEND_FAILED,
            "Failed to send email notification. Please try again later.",
            String.format("Email send failed to %s: %s", recipient, error),
            recipient, error
        );
    }

    /**
     * Creates an exception for SMS send failure.
     *
     * @param phoneNumber the phone number
     * @param error the error details
     * @return the notification exception
     */
    public static NotificationException smsSendFailed(String phoneNumber, String error) {
        return new NotificationException(
            SMS_SEND_FAILED,
            "Failed to send SMS notification. Please try again later.",
            String.format("SMS send failed to %s: %s", phoneNumber, error),
            phoneNumber, error
        );
    }

    /**
     * Creates an exception for push notification failure.
     *
     * @param deviceId the device ID
     * @param error the error details
     * @return the notification exception
     */
    public static NotificationException pushNotificationFailed(String deviceId, String error) {
        return new NotificationException(
            PUSH_NOTIFICATION_FAILED,
            "Failed to send push notification. Please try again later.",
            String.format("Push notification send failed to device %s: %s", deviceId, error),
            deviceId, error
        );
    }

    /**
     * Creates an exception for template not found.
     *
     * @param templateName the template name
     * @return the notification exception
     */
    public static NotificationException templateNotFound(String templateName) {
        return new NotificationException(
            TEMPLATE_NOT_FOUND,
            "Notification template not found.",
            String.format("Template not found: %s", templateName),
            templateName
        );
    }

    /**
     * Creates an exception for recipient not found.
     *
     * @param recipientId the recipient ID
     * @param recipientType the recipient type
     * @return the notification exception
     */
    public static NotificationException recipientNotFound(Long recipientId, String recipientType) {
        return new NotificationException(
            RECIPIENT_NOT_FOUND,
            "Notification recipient not found.",
            String.format("Recipient not found: %s %s", recipientType, recipientId),
            recipientId, recipientType
        );
    }

    /**
     * Creates an exception for notification limit exceeded.
     *
     * @param limit the limit that was exceeded
     * @return the notification exception
     */
    public static NotificationException notificationLimitExceeded(String limit) {
        return new NotificationException(
            NOTIFICATION_LIMIT_EXCEEDED,
            String.format("Notification limit exceeded: %s", limit),
            String.format("Notification limit exceeded: %s", limit),
            limit
        );
    }

    /**
     * Creates an exception for invalid recipient.
     *
     * @param recipient the invalid recipient
     * @param reason the reason for invalidity
     * @return the notification exception
     */
    public static NotificationException invalidRecipient(String recipient, String reason) {
        return new NotificationException(
            INVALID_RECIPIENT,
            String.format("Invalid notification recipient: %s", reason),
            String.format("Invalid recipient %s: %s", recipient, reason),
            recipient, reason
        );
    }

    /**
     * Creates an exception for expired notification.
     *
     * @param notificationId the notification ID
     * @return the notification exception
     */
    public static NotificationException notificationExpired(Long notificationId) {
        return new NotificationException(
            NOTIFICATION_EXPIRED,
            "Notification has expired and cannot be delivered.",
            String.format("Notification expired: %s", notificationId),
            notificationId
        );
    }

    /**
     * Creates an exception for delivery failure.
     *
     * @param channel the delivery channel
     * @param error the error details
     * @return the notification exception
     */
    public static NotificationException deliveryFailed(String channel, String error) {
        return new NotificationException(
            DELIVERY_FAILED,
            String.format("Failed to deliver notification via %s. Please try again later.", channel),
            String.format("Delivery failed via %s: %s", channel, error),
            channel, error
        );
    }

    /**
     * Creates an exception for unsupported channel.
     *
     * @param channel the unsupported channel
     * @return the notification exception
     */
    public static NotificationException unsupportedChannel(String channel) {
        return new NotificationException(
            UNSUPPORTED_CHANNEL,
            String.format("Notification channel '%s' is not supported.", channel),
            String.format("Unsupported notification channel: %s", channel),
            channel
        );
    }
}
