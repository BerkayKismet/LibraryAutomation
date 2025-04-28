package com.library.notificationservice.service.impl;

import com.library.notificationservice.model.NotificationType;
import com.library.notificationservice.service.NotificationDeliveryService;
import org.springframework.stereotype.Service;

@Service
public class EmailNotificationService implements NotificationDeliveryService {
    @Override
    public void sendNotification(Long userId, NotificationType type, String message, String userEmail) {
        // E-posta gönderme simülasyonu
        System.out.println("E-posta gönderiliyor...");
        System.out.println("Alıcı: " + userEmail);
        System.out.println("Konu: " + type.name());
        System.out.println("Mesaj: " + message);
    }
} 