package com.library.notificationservice.service.impl;

import com.library.notificationservice.service.EmailService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailServiceImpl implements EmailService {
    @Override
    public void sendEmail(String to, String subject, String content) {
        System.out.println("E-posta gönderiliyor...");
        System.out.println("Alıcı: " + to);
        System.out.println("Konu: " + subject);
        System.out.println("İçerik: " + content);
        System.out.println("E-posta başarıyla gönderildi (simülasyon)");
    }

    @Override
    public void sendNotificationEmail(String to, String notificationType, String message) {
        String subject = "Kütüphane Bildirimi - " + notificationType;
        String content = String.format(
            "Sayın Kullanıcımız,\n\n" +
            "Yeni bir bildiriminiz var:\n\n" +
            "Bildirim Türü: %s\n" +
            "Mesaj: %s\n\n" +
            "Saygılarımızla,\n" +
            "Kütüphane Yönetimi",
            notificationType,
            message
        );
        sendEmail(to, subject, content);
    }
} 