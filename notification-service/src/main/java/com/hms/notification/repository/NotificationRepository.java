package com.hms.notification.repository;

import com.hms.notification.entity.Notification;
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
public interface NotificationRepository extends JpaRepository<Notification, Long> {

    List<Notification> findByRecipientIdAndRecipientType(Long recipientId, Notification.RecipientType recipientType);

    Page<Notification> findByRecipientIdAndRecipientType(Long recipientId, Notification.RecipientType recipientType, Pageable pageable);

    List<Notification> findByRecipientIdAndRecipientTypeAndStatus(Long recipientId, Notification.RecipientType recipientType, Notification.NotificationStatus status);

    List<Notification> findByStatus(Notification.NotificationStatus status);

    List<Notification> findByType(Notification.NotificationType type);

    List<Notification> findByPriority(Notification.NotificationPriority priority);

    List<Notification> findByChannel(Notification.NotificationChannel channel);

    @Query("SELECT n FROM Notification n WHERE n.scheduledAt <= :now AND n.status = 'PENDING'")
    List<Notification> findPendingNotificationsToBeSent(@Param("now") LocalDateTime now);

    @Query("SELECT n FROM Notification n WHERE n.recipientId = :recipientId AND n.recipientType = :recipientType AND n.status != 'READ' ORDER BY n.createdOn DESC")
    List<Notification> findUnreadNotificationsByRecipient(@Param("recipientId") Long recipientId, @Param("recipientType") Notification.RecipientType recipientType);

    @Query("SELECT n FROM Notification n WHERE n.recipientId = :recipientId AND n.recipientType = :recipientType AND n.status = 'FAILED' AND n.retryCount < n.maxRetries")
    List<Notification> findFailedNotificationsForRetry(@Param("recipientId") Long recipientId, @Param("recipientType") Notification.RecipientType recipientType);

    @Query("SELECT n FROM Notification n WHERE n.title ILIKE %:title% OR n.message ILIKE %:message%")
    List<Notification> findByTitleOrMessageContaining(@Param("title") String title, @Param("message") String message);

    @Query("SELECT n FROM Notification n WHERE n.recipientId = :recipientId AND n.recipientType = :recipientType AND n.createdOn BETWEEN :startDate AND :endDate")
    List<Notification> findByRecipientAndDateRange(@Param("recipientId") Long recipientId, @Param("recipientType") Notification.RecipientType recipientType, @Param("startDate") LocalDateTime startDate, @Param("endDate") LocalDateTime endDate);

    @Query("SELECT COUNT(n) FROM Notification n WHERE n.recipientId = :recipientId AND n.recipientType = :recipientType AND n.status = 'UNREAD'")
    Long countUnreadNotificationsByRecipient(@Param("recipientId") Long recipientId, @Param("recipientType") Notification.RecipientType recipientType);

    @Query("SELECT COUNT(n) FROM Notification n WHERE n.status = :status")
    Long countByStatus(@Param("status") Notification.NotificationStatus status);

    @Query("SELECT n FROM Notification n WHERE n.referenceId = :referenceId AND n.referenceType = :referenceType")
    List<Notification> findByReference(@Param("referenceId") String referenceId, @Param("referenceType") String referenceType);

    @Query("SELECT n FROM Notification n WHERE n.channel = :channel AND n.status = 'PENDING' AND n.retryCount < n.maxRetries")
    List<Notification> findPendingNotificationsByChannel(@Param("channel") Notification.NotificationChannel channel);
}
