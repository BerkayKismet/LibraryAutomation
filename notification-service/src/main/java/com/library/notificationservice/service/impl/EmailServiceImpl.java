package com.library.notificationservice.service.impl;

import com.library.notificationservice.service.EmailService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class EmailServiceImpl implements EmailService {
    
    @Override
    public void sendEmail(String to, String subject, String content) {
        log.info("=== MOCK E-POSTA GÖNDERİMİ ===");
        log.info("Alıcı: {}", to);
        log.info("Konu: {}", subject);
        log.info("İçerik: {}", content);
        log.info("=============================");
    }

    @Override
    public void sendNotificationEmail(String to, String notificationType, String message) {
        log.info("=== MOCK BİLDİRİM E-POSTASI ===");
        log.info("Alıcı: {}", to);
        log.info("Bildirim Türü: {}", notificationType);
        log.info("Mesaj: {}", message);
        log.info("=============================");
    }
} 