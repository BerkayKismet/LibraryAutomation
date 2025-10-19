package com.library.notificationservice.service.impl;

import com.library.notificationservice.model.NotificationType;
import com.library.notificationservice.service.NotificationDeliveryService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.context.annotation.Primary;

@Service
@Primary
@Slf4j
public class NotificationDeliveryServiceImpl implements NotificationDeliveryService {

    @Override
    public void sendNotification(Long userId, NotificationType type, String message, String userEmail) {
        // E-posta simülasyonu
        log.info("E-posta gönderiliyor - Kullanıcı ID: {}, E-posta: {}, Tip: {}, Mesaj: {}", 
                userId, userEmail, type, message);
        
        // SMS simülasyonu
        log.info("SMS gönderiliyor - Kullanıcı ID: {}, Tip: {}, Mesaj: {}", 
                userId, type, message);
    }
} 