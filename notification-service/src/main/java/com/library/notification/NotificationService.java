package com.library.notification;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class NotificationService {
    private final NotificationRepository notificationRepository;

    @Autowired
    public NotificationService(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
    }

    public Notification createNotification(String title, String message) {
        Notification notification = new Notification();
        notification.setTitle(title);
        notification.setMessage(message);
        notification.setCreatedAt(LocalDateTime.now());
        return notificationRepository.save(notification);
    }

    public List<Notification> getAllNotifications() {
        return notificationRepository.findAll();
    }

    public void createBookBorrowedNotification(String bookTitle) {
        createNotification(
            "Kitap Ödünç Alındı",
            bookTitle + " kitabı ödünç alındı."
        );
    }

    public void createBookReturnedNotification(String bookTitle) {
        createNotification(
            "Kitap İade Edildi",
            bookTitle + " kitabı iade edildi."
        );
    }
} 