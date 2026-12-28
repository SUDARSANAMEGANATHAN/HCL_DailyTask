package com.mangala.auth.repository;

import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.mangala.auth.entity.Notification;
import com.mangala.auth.enums.NotificationType;

@Repository
public interface NotificationRepository
        extends JpaRepository<Notification, Long> {

    Page<Notification>
        findByUser_UserIdOrderByCreatedAtDescNotificationIdDesc(
            Long userId,
            Pageable pageable);

    Page<Notification>
        findByUser_UserIdAndReadFalseOrderByCreatedAtDescNotificationIdDesc(
            Long userId,
            Pageable pageable);

    Page<Notification>
        findByUser_UserIdAndNotificationType(
            Long userId,
            NotificationType notificationType,
            Pageable pageable);

    long countByUser_UserIdAndReadFalse(Long userId);

    Optional<Notification>
        findByNotificationIdAndUser_UserId(
            Long notificationId,
            Long userId);

    @Modifying(
        clearAutomatically = true,
        flushAutomatically = true
    )
    @Query("""
        UPDATE Notification n
        SET n.read = true,
            n.readAt = :readAt
        WHERE n.user.userId = :userId
        AND n.read = false
        """)
    int markAllAsRead(
            @Param("userId") Long userId,
            @Param("readAt") LocalDateTime readAt);
}