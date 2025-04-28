package com.library.notificationservice.service;

public interface EmailService {
    void sendEmail(String to, String subject, String content);
    void sendNotificationEmail(String to, String notificationType, String message);
} 