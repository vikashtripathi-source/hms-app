package com.hms.notification.controller;

import com.hms.common.dto.ApiResponse;
import com.hms.notification.dto.NotificationCreateDto;
import com.hms.notification.dto.NotificationDto;
import com.hms.notification.entity.Notification;
import com.hms.notification.service.NotificationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/notifications")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Notification Management", description = "APIs for managing system notifications")
@SecurityRequirement(name = "Bearer Authentication")
public class NotificationController {

    private final NotificationService notificationService;

    @Operation(summary = "Create a new notification", description = "Creates a new notification with specified details")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "201", description = "Notification created successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid input"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @PostMapping
    @PreAuthorize("hasAuthority('NOTIFICATION_CREATE')")
    public ResponseEntity<ApiResponse<NotificationDto>> createNotification(
            @Valid @RequestBody NotificationCreateDto notificationCreateDto,
            @RequestHeader(value = "X-User-Id", defaultValue = "system") String userId) {
        
        log.info("Creating new notification: {}", notificationCreateDto.getTitle());
        ApiResponse<NotificationDto> response = notificationService.createNotification(notificationCreateDto, userId);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @Operation(summary = "Get notification by ID", description = "Retrieves notification details by its ID")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Notification found"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Notification not found"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('NOTIFICATION_READ')")
    public ResponseEntity<ApiResponse<NotificationDto>> getNotificationById(
            @Parameter(description = "Notification ID") @PathVariable Long id) {
        
        log.info("Fetching notification with ID: {}", id);
        ApiResponse<NotificationDto> response = notificationService.getNotificationById(id);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get notifications by recipient", description = "Retrieves notifications for a specific recipient")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Notifications retrieved successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @GetMapping("/recipient/{recipientId}/type/{recipientType}")
    @PreAuthorize("hasAuthority('NOTIFICATION_READ') or (hasAuthority('SELF_NOTIFICATION_READ') and @userService.isCurrentUser(#recipientId))")
    public ResponseEntity<ApiResponse<List<NotificationDto>>> getNotificationsByRecipient(
            @Parameter(description = "Recipient ID") @PathVariable Long recipientId,
            @Parameter(description = "Recipient type") @PathVariable Notification.RecipientType recipientType) {
        
        log.info("Fetching notifications for recipient: {} - {}", recipientId, recipientType);
        ApiResponse<List<NotificationDto>> response = notificationService.getNotificationsByRecipient(recipientId, recipientType);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get notifications by recipient with pagination", description = "Retrieves paginated notifications for a specific recipient")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Notifications retrieved successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @GetMapping("/recipient/{recipientId}/type/{recipientType}/paginated")
    @PreAuthorize("hasAuthority('NOTIFICATION_READ') or (hasAuthority('SELF_NOTIFICATION_READ') and @userService.isCurrentUser(#recipientId))")
    public ResponseEntity<ApiResponse<Page<NotificationDto>>> getNotificationsByRecipientPaginated(
            @Parameter(description = "Recipient ID") @PathVariable Long recipientId,
            @Parameter(description = "Recipient type") @PathVariable Notification.RecipientType recipientType,
            @Parameter(description = "Page number (0-based)") @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Page size") @RequestParam(defaultValue = "10") int size,
            @Parameter(description = "Sort field") @RequestParam(defaultValue = "createdOn") String sortBy,
            @Parameter(description = "Sort direction") @RequestParam(defaultValue = "desc") String sortDir) {
        
        log.info("Fetching paginated notifications for recipient: {} - {}", recipientId, recipientType);
        
        Sort sort = sortDir.equalsIgnoreCase("desc") ? 
                Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page, size, sort);
        
        ApiResponse<Page<NotificationDto>> response = notificationService.getNotificationsByRecipientPaginated(recipientId, recipientType, pageable);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get unread notifications", description = "Retrieves unread notifications for a specific recipient")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Unread notifications retrieved successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @GetMapping("/unread/{recipientId}/type/{recipientType}")
    @PreAuthorize("hasAuthority('NOTIFICATION_READ') or (hasAuthority('SELF_NOTIFICATION_READ') and @userService.isCurrentUser(#recipientId))")
    public ResponseEntity<ApiResponse<List<NotificationDto>>> getUnreadNotifications(
            @Parameter(description = "Recipient ID") @PathVariable Long recipientId,
            @Parameter(description = "Recipient type") @PathVariable Notification.RecipientType recipientType) {
        
        log.info("Fetching unread notifications for recipient: {} - {}", recipientId, recipientType);
        ApiResponse<List<NotificationDto>> response = notificationService.getUnreadNotifications(recipientId, recipientType);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get unread count", description = "Returns count of unread notifications for a recipient")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Unread count retrieved successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @GetMapping("/unread/count/{recipientId}/type/{recipientType}")
    @PreAuthorize("hasAuthority('NOTIFICATION_READ') or (hasAuthority('SELF_NOTIFICATION_READ') and @userService.isCurrentUser(#recipientId))")
    public ResponseEntity<ApiResponse<Long>> getUnreadCount(
            @Parameter(description = "Recipient ID") @PathVariable Long recipientId,
            @Parameter(description = "Recipient type") @PathVariable Notification.RecipientType recipientType) {
        
        log.info("Counting unread notifications for recipient: {} - {}", recipientId, recipientType);
        ApiResponse<Long> response = notificationService.getUnreadCount(recipientId, recipientType);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get notifications by status", description = "Retrieves notifications by status")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Notifications retrieved successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @GetMapping("/status/{status}")
    @PreAuthorize("hasAuthority('NOTIFICATION_READ')")
    public ResponseEntity<ApiResponse<List<NotificationDto>>> getNotificationsByStatus(
            @Parameter(description = "Notification status") @PathVariable Notification.NotificationStatus status) {
        
        log.info("Fetching notifications with status: {}", status);
        ApiResponse<List<NotificationDto>> response = notificationService.getNotificationsByStatus(status);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get notifications by type", description = "Retrieves notifications by type")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Notifications retrieved successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @GetMapping("/type/{type}")
    @PreAuthorize("hasAuthority('NOTIFICATION_READ')")
    public ResponseEntity<ApiResponse<List<NotificationDto>>> getNotificationsByType(
            @Parameter(description = "Notification type") @PathVariable Notification.NotificationType type) {
        
        log.info("Fetching notifications with type: {}", type);
        ApiResponse<List<NotificationDto>> response = notificationService.getNotificationsByType(type);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get notifications by priority", description = "Retrieves notifications by priority")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Notifications retrieved successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @GetMapping("/priority/{priority}")
    @PreAuthorize("hasAuthority('NOTIFICATION_READ')")
    public ResponseEntity<ApiResponse<List<NotificationDto>>> getNotificationsByPriority(
            @Parameter(description = "Notification priority") @PathVariable Notification.NotificationPriority priority) {
        
        log.info("Fetching notifications with priority: {}", priority);
        ApiResponse<List<NotificationDto>> response = notificationService.getNotificationsByPriority(priority);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Search notifications", description = "Searches notifications by title or message")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Notifications searched successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @GetMapping("/search")
    @PreAuthorize("hasAuthority('NOTIFICATION_READ')")
    public ResponseEntity<ApiResponse<List<NotificationDto>>> searchNotifications(
            @Parameter(description = "Search keyword") @RequestParam String keyword) {
        
        log.info("Searching notifications with keyword: {}", keyword);
        ApiResponse<List<NotificationDto>> response = notificationService.searchNotifications(keyword);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Mark notification as read", description = "Marks a specific notification as read")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Notification marked as read"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Notification not found"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @PatchMapping("/{id}/read")
    @PreAuthorize("hasAuthority('NOTIFICATION_UPDATE') or (hasAuthority('SELF_NOTIFICATION_UPDATE') and @userService.isNotificationOwner(#id))")
    public ResponseEntity<ApiResponse<NotificationDto>> markAsRead(
            @Parameter(description = "Notification ID") @PathVariable Long id) {
        
        log.info("Marking notification as read: {}", id);
        ApiResponse<NotificationDto> response = notificationService.markAsRead(id);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Mark multiple notifications as read", description = "Marks multiple notifications as read")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Notifications marked as read"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @PatchMapping("/read-multiple")
    @PreAuthorize("hasAuthority('NOTIFICATION_UPDATE')")
    public ResponseEntity<ApiResponse<Void>> markMultipleAsRead(
            @Parameter(description = "Notification IDs") @RequestBody List<Long> ids) {
        
        log.info("Marking {} notifications as read", ids.size());
        ApiResponse<Void> response = notificationService.markMultipleAsRead(ids);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Mark notification as sent", description = "Marks a notification as sent")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Notification marked as sent"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Notification not found"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @PatchMapping("/{id}/sent")
    @PreAuthorize("hasAuthority('NOTIFICATION_UPDATE')")
    public ResponseEntity<ApiResponse<NotificationDto>> markAsSent(
            @Parameter(description = "Notification ID") @PathVariable Long id) {
        
        log.info("Marking notification as sent: {}", id);
        ApiResponse<NotificationDto> response = notificationService.markAsSent(id);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Mark notification as delivered", description = "Marks a notification as delivered")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Notification marked as delivered"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Notification not found"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @PatchMapping("/{id}/delivered")
    @PreAuthorize("hasAuthority('NOTIFICATION_UPDATE')")
    public ResponseEntity<ApiResponse<NotificationDto>> markAsDelivered(
            @Parameter(description = "Notification ID") @PathVariable Long id) {
        
        log.info("Marking notification as delivered: {}", id);
        ApiResponse<NotificationDto> response = notificationService.markAsDelivered(id);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Mark notification as failed", description = "Marks a notification as failed with error message")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Notification marked as failed"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Notification not found"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @PatchMapping("/{id}/failed")
    @PreAuthorize("hasAuthority('NOTIFICATION_UPDATE')")
    public ResponseEntity<ApiResponse<NotificationDto>> markAsFailed(
            @Parameter(description = "Notification ID") @PathVariable Long id,
            @Parameter(description = "Error message") @RequestParam String errorMessage) {
        
        log.info("Marking notification as failed: {}", id);
        ApiResponse<NotificationDto> response = notificationService.markAsFailed(id, errorMessage);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get pending notifications", description = "Retrieves pending notifications scheduled to be sent")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Pending notifications retrieved successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @GetMapping("/pending")
    @PreAuthorize("hasAuthority('NOTIFICATION_READ')")
    public ResponseEntity<ApiResponse<List<NotificationDto>>> getPendingNotifications() {
        
        log.info("Fetching pending notifications to be sent");
        ApiResponse<List<NotificationDto>> response = notificationService.getPendingNotifications();
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get notifications for retry", description = "Retrieves failed notifications that can be retried")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Failed notifications for retry retrieved successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @GetMapping("/retry")
    @PreAuthorize("hasAuthority('NOTIFICATION_READ')")
    public ResponseEntity<ApiResponse<List<NotificationDto>>> getNotificationsForRetry() {
        
        log.info("Fetching failed notifications for retry");
        ApiResponse<List<NotificationDto>> response = notificationService.getNotificationsForRetry();
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Delete notification", description = "Deletes a notification by its ID")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Notification deleted successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Notification not found"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Access denied")
    })
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('NOTIFICATION_DELETE')")
    public ResponseEntity<ApiResponse<Void>> deleteNotification(
            @Parameter(description = "Notification ID") @PathVariable Long id) {
        
        log.info("Deleting notification with ID: {}", id);
        ApiResponse<Void> response = notificationService.deleteNotification(id);
        return ResponseEntity.ok(response);
    }
}
