package com.library.notificationservice.service;

import com.library.notificationservice.model.Notification;
import com.library.notificationservice.model.NotificationType;
import java.util.List;

public interface NotificationService {
    Notification createNotification(Long userId, NotificationType type, String message, String userEmail);
    List<Notification> getUserNotifications(Long userId);
    List<Notification> getUnreadNotifications(Long userId);
    long getUnreadNotificationCount(Long userId);
    void markAsRead(Long notificationId);
} 