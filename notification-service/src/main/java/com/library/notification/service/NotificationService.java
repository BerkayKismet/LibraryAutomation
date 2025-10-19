package com.library.notification.service;

public interface NotificationService {
    void sendNotification(String title, String message, String recipientEmail);
} 