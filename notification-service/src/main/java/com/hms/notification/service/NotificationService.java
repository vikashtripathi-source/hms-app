package com.hms.notification.service;

import com.hms.common.dto.ApiResponse;
import com.hms.common.exception.ValidationException;
import com.hms.common.exception.ResourceNotFoundException;
import com.hms.notification.dto.NotificationCreateDto;
import com.hms.notification.dto.NotificationDto;
import com.hms.notification.entity.Notification;
import com.hms.notification.repository.NotificationRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class NotificationService {

    private final NotificationRepository notificationRepository;

    public ApiResponse<NotificationDto> createNotification(NotificationCreateDto notificationCreateDto, String createdBy) {
        log.info("Creating new notification: {}", notificationCreateDto.getTitle());

        Notification notification = new Notification();
        notification.setTitle(notificationCreateDto.getTitle());
        notification.setMessage(notificationCreateDto.getMessage());
        notification.setType(notificationCreateDto.getType());
        notification.setPriority(notificationCreateDto.getPriority());
        notification.setRecipientId(notificationCreateDto.getRecipientId());
        notification.setRecipientType(notificationCreateDto.getRecipientType());
        notification.setChannel(notificationCreateDto.getChannel());
        notification.setStatus(Notification.NotificationStatus.PENDING);
        notification.setScheduledAt(notificationCreateDto.getScheduledAt());
        notification.setMaxRetries(notificationCreateDto.getMaxRetries());
        notification.setReferenceId(notificationCreateDto.getReferenceId());
        notification.setReferenceType(notificationCreateDto.getReferenceType());
        notification.setCreatedBy(createdBy);
        notification.setCreatedOn(LocalDateTime.now());
        notification.setRetryCount(0);

        Notification savedNotification = notificationRepository.save(notification);
        NotificationDto notificationDto = mapToNotificationDto(savedNotification);

        log.info("Notification created successfully with ID: {}", savedNotification.getId());
        return ApiResponse.success(notificationDto, "Notification created successfully");
    }

    public ApiResponse<NotificationDto> getNotificationById(Long id) {
        log.info("Fetching notification with ID: {}", id);

        Notification notification = notificationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Notification not found with ID: " + id));

        NotificationDto notificationDto = mapToNotificationDto(notification);
        return ApiResponse.success(notificationDto, "Notification fetched successfully");
    }

    public ApiResponse<List<NotificationDto>> getNotificationsByRecipient(Long recipientId, Notification.RecipientType recipientType) {
        log.info("Fetching notifications for recipient: {} - {}", recipientId, recipientType);

        List<Notification> notifications = notificationRepository.findByRecipientIdAndRecipientType(recipientId, recipientType);
        List<NotificationDto> notificationDtos = notifications.stream()
                .map(this::mapToNotificationDto)
                .collect(Collectors.toList());

        return ApiResponse.success(notificationDtos, "Notifications fetched successfully");
    }

    public ApiResponse<Page<NotificationDto>> getNotificationsByRecipientPaginated(Long recipientId, Notification.RecipientType recipientType, Pageable pageable) {
        log.info("Fetching paginated notifications for recipient: {} - {}", recipientId, recipientType);

        Page<Notification> notificationPage = notificationRepository.findByRecipientIdAndRecipientType(recipientId, recipientType, pageable);
        Page<NotificationDto> notificationDtoPage = notificationPage.map(this::mapToNotificationDto);

        return ApiResponse.success(notificationDtoPage, "Notifications fetched successfully");
    }

    public ApiResponse<List<NotificationDto>> getUnreadNotifications(Long recipientId, Notification.RecipientType recipientType) {
        log.info("Fetching unread notifications for recipient: {} - {}", recipientId, recipientType);

        List<Notification> notifications = notificationRepository.findUnreadNotificationsByRecipient(recipientId, recipientType);
        List<NotificationDto> notificationDtos = notifications.stream()
                .map(this::mapToNotificationDto)
                .collect(Collectors.toList());

        return ApiResponse.success(notificationDtos, "Unread notifications fetched successfully");
    }

    public ApiResponse<List<NotificationDto>> getNotificationsByStatus(Notification.NotificationStatus status) {
        log.info("Fetching notifications with status: {}", status);

        List<Notification> notifications = notificationRepository.findByStatus(status);
        List<NotificationDto> notificationDtos = notifications.stream()
                .map(this::mapToNotificationDto)
                .collect(Collectors.toList());

        return ApiResponse.success(notificationDtos, "Notifications fetched successfully");
    }

    public ApiResponse<List<NotificationDto>> getNotificationsByType(Notification.NotificationType type) {
        log.info("Fetching notifications with type: {}", type);

        List<Notification> notifications = notificationRepository.findByType(type);
        List<NotificationDto> notificationDtos = notifications.stream()
                .map(this::mapToNotificationDto)
                .collect(Collectors.toList());

        return ApiResponse.success(notificationDtos, "Notifications fetched successfully");
    }

    public ApiResponse<List<NotificationDto>> getNotificationsByPriority(Notification.NotificationPriority priority) {
        log.info("Fetching notifications with priority: {}", priority);

        List<Notification> notifications = notificationRepository.findByPriority(priority);
        List<NotificationDto> notificationDtos = notifications.stream()
                .map(this::mapToNotificationDto)
                .collect(Collectors.toList());

        return ApiResponse.success(notificationDtos, "Notifications fetched successfully");
    }

    public ApiResponse<List<NotificationDto>> searchNotifications(String keyword) {
        log.info("Searching notifications with keyword: {}", keyword);

        List<Notification> notifications = notificationRepository.findByTitleOrMessageContaining(keyword, keyword);
        List<NotificationDto> notificationDtos = notifications.stream()
                .map(this::mapToNotificationDto)
                .collect(Collectors.toList());

        return ApiResponse.success(notificationDtos, "Notifications searched successfully");
    }

    public ApiResponse<NotificationDto> markAsRead(Long id) {
        log.info("Marking notification as read: {}", id);

        Notification notification = notificationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Notification", "id", id));

        if (notification.getStatus() == Notification.NotificationStatus.READ) {
            throw ValidationException.invalidStatusTransition(notification.getStatus().toString(), "READ", "Notification");
        }

        notification.setStatus(Notification.NotificationStatus.READ);
        notification.setReadAt(LocalDateTime.now());
        notification.setModifiedOn(LocalDateTime.now());

        Notification updatedNotification = notificationRepository.save(notification);
        NotificationDto notificationDto = mapToNotificationDto(updatedNotification);

        log.info("Notification marked as read successfully: {}", id);
        return ApiResponse.success(notificationDto, "Notification marked as read successfully");
    }

    public ApiResponse<Void> markMultipleAsRead(List<Long> ids) {
        log.info("Marking {} notifications as read", ids.size());

        List<Notification> notifications = notificationRepository.findAllById(ids);
        
        notifications.forEach(notification -> {
            if (notification.getStatus() != Notification.NotificationStatus.READ) {
                notification.setStatus(Notification.NotificationStatus.READ);
                notification.setReadAt(LocalDateTime.now());
                notification.setModifiedOn(LocalDateTime.now());
            }
        });

        notificationRepository.saveAll(notifications);

        log.info("Notifications marked as read successfully");
        return ApiResponse.success(null, "Notifications marked as read successfully");
    }

    public ApiResponse<NotificationDto> markAsSent(Long id) {
        log.info("Marking notification as sent: {}", id);

        Notification notification = notificationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Notification not found with ID: " + id));

        notification.setStatus(Notification.NotificationStatus.SENT);
        notification.setSentAt(LocalDateTime.now());
        notification.setModifiedOn(LocalDateTime.now());

        Notification updatedNotification = notificationRepository.save(notification);
        NotificationDto notificationDto = mapToNotificationDto(updatedNotification);

        log.info("Notification marked as sent successfully: {}", id);
        return ApiResponse.success(notificationDto, "Notification marked as sent successfully");
    }

    public ApiResponse<NotificationDto> markAsDelivered(Long id) {
        log.info("Marking notification as delivered: {}", id);

        Notification notification = notificationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Notification not found with ID: " + id));

        notification.setStatus(Notification.NotificationStatus.DELIVERED);
        notification.setModifiedOn(LocalDateTime.now());

        Notification updatedNotification = notificationRepository.save(notification);
        NotificationDto notificationDto = mapToNotificationDto(updatedNotification);

        log.info("Notification marked as delivered successfully: {}", id);
        return ApiResponse.success(notificationDto, "Notification marked as delivered successfully");
    }

    public ApiResponse<NotificationDto> markAsFailed(Long id, String errorMessage) {
        log.info("Marking notification as failed: {}", id);

        Notification notification = notificationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Notification not found with ID: " + id));

        notification.setStatus(Notification.NotificationStatus.FAILED);
        notification.setErrorMessage(errorMessage);
        notification.setRetryCount(notification.getRetryCount() + 1);
        notification.setModifiedOn(LocalDateTime.now());

        Notification updatedNotification = notificationRepository.save(notification);
        NotificationDto notificationDto = mapToNotificationDto(updatedNotification);

        log.info("Notification marked as failed successfully: {}", id);
        return ApiResponse.success(notificationDto, "Notification marked as failed successfully");
    }

    public ApiResponse<Void> deleteNotification(Long id) {
        log.info("Deleting notification with ID: {}", id);

        Notification notification = notificationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Notification not found with ID: " + id));

        notificationRepository.delete(notification);

        log.info("Notification deleted successfully with ID: {}", id);
        return ApiResponse.success(null, "Notification deleted successfully");
    }

    public ApiResponse<Long> getUnreadCount(Long recipientId, Notification.RecipientType recipientType) {
        log.info("Counting unread notifications for recipient: {} - {}", recipientId, recipientType);

        Long count = notificationRepository.countUnreadNotificationsByRecipient(recipientId, recipientType);
        return ApiResponse.success(count, "Unread notifications count retrieved successfully");
    }

    public ApiResponse<List<NotificationDto>> getPendingNotifications() {
        log.info("Fetching pending notifications to be sent");

        List<Notification> notifications = notificationRepository.findPendingNotificationsToBeSent(LocalDateTime.now());
        List<NotificationDto> notificationDtos = notifications.stream()
                .map(this::mapToNotificationDto)
                .collect(Collectors.toList());

        return ApiResponse.success(notificationDtos, "Pending notifications fetched successfully");
    }

    public ApiResponse<List<NotificationDto>> getNotificationsForRetry() {
        log.info("Fetching failed notifications for retry");

        List<Notification> notifications = notificationRepository.findByStatus(Notification.NotificationStatus.FAILED)
                .stream()
                .filter(n -> n.getRetryCount() < n.getMaxRetries())
                .collect(Collectors.toList());

        List<NotificationDto> notificationDtos = notifications.stream()
                .map(this::mapToNotificationDto)
                .collect(Collectors.toList());

        return ApiResponse.success(notificationDtos, "Failed notifications for retry fetched successfully");
    }

    private NotificationDto mapToNotificationDto(Notification notification) {
        return NotificationDto.builder()
                .id(notification.getId())
                .title(notification.getTitle())
                .message(notification.getMessage())
                .type(notification.getType())
                .priority(notification.getPriority())
                .recipientId(notification.getRecipientId())
                .recipientType(notification.getRecipientType())
                .channel(notification.getChannel())
                .status(notification.getStatus())
                .scheduledAt(notification.getScheduledAt())
                .sentAt(notification.getSentAt())
                .readAt(notification.getReadAt())
                .retryCount(notification.getRetryCount())
                .maxRetries(notification.getMaxRetries())
                .errorMessage(notification.getErrorMessage())
                .referenceId(notification.getReferenceId())
                .referenceType(notification.getReferenceType())
                .createdBy(notification.getCreatedBy())
                .createdOn(notification.getCreatedOn())
                .modifiedBy(notification.getModifiedBy())
                .modifiedOn(notification.getModifiedOn())
                .build();
    }
}
