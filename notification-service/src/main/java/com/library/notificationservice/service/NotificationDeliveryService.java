package com.library.notificationservice.service;

import com.library.notificationservice.model.NotificationType;

public interface NotificationDeliveryService {
    void sendNotification(Long userId, NotificationType type, String message, String userEmail);
} 