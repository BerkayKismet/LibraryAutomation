package com.library.notificationservice.service.impl;

import com.library.notificationservice.model.Notification;
import com.library.notificationservice.model.NotificationType;
import com.library.notificationservice.repository.NotificationRepository;
import com.library.notificationservice.service.NotificationService;
import com.library.notificationservice.service.NotificationDeliveryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class NotificationServiceImpl implements NotificationService {
    private final NotificationRepository notificationRepository;
    private final NotificationDeliveryService notificationDeliveryService;

    @Override
    public Notification createNotification(Long userId, NotificationType type, String message, String userEmail) {
        Notification notification = new Notification();
        notification.setUserId(userId);
        notification.setType(type);
        notification.setMessage(message);
        Notification savedNotification = notificationRepository.save(notification);
        
        notificationDeliveryService.sendNotification(userId, type, message, userEmail);
        
        return savedNotification;
    }

    @Override
    public List<Notification> getUserNotifications(Long userId) {
        return notificationRepository.findByUserIdOrderByIdDesc(userId);
    }

    @Override
    public List<Notification> getUnreadNotifications(Long userId) {
        return notificationRepository.findByUserIdAndIsReadFalseOrderByIdDesc(userId);
    }

    @Override
    public long getUnreadNotificationCount(Long userId) {
        return notificationRepository.countByUserIdAndIsReadFalse(userId);
    }

    @Override
    public void markAsRead(Long notificationId) {
        notificationRepository.findById(notificationId).ifPresent(notification -> {
            notification.setRead(true);
            notificationRepository.save(notification);
        });
    }
} 