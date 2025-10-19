package com.library.notificationservice.service.impl;

import com.library.notificationservice.model.NotificationType;
import com.library.notificationservice.service.NotificationDeliveryService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class EmailNotificationService implements NotificationDeliveryService {
    @Override
    public void sendNotification(Long userId, NotificationType type, String message, String userEmail) {
        log.info("E-posta bildirim simülasyonu - Kullanıcı ID: {}, E-posta: {}, Tip: {}, Mesaj: {}", 
                userId, userEmail, type, message);
    }
} 