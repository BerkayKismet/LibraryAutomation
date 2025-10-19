package com.library.notification.service.impl;

import com.library.notification.entity.Notification;
import com.library.notification.repository.NotificationRepository;
import com.library.notification.service.NotificationService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class NotificationServiceImpl implements NotificationService {

    private final NotificationRepository notificationRepository;

    public NotificationServiceImpl(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
    }

    @Override
    public void sendNotification(String title, String message, String recipientEmail) {
        log.info("Bildirim kaydediliyor - Başlık: {}, Mesaj: {}, Alıcı: {}", title, message, recipientEmail);
        
        try {
            Notification notification = Notification.builder()
                    .title(title)
                    .message(message)
                    .recipientEmail(recipientEmail)
                    .build();
            
            notificationRepository.save(notification);
            log.info("Bildirim başarıyla kaydedildi: {}", recipientEmail);
        } catch (Exception e) {
            log.error("Bildirim kaydedilirken hata oluştu: {}", e.getMessage());
            throw new RuntimeException("Bildirim kaydedilemedi: " + e.getMessage());
        }
    }
} 