package com.library.frontend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import org.springframework.beans.factory.annotation.Value;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

    private final RestTemplate restTemplate;
    
    @Value("${notification.service.url}")
    private String notificationServiceUrl;

    @Autowired
    public NotificationController(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @GetMapping
    public ResponseEntity<?> getAllNotifications() {
        return restTemplate.getForEntity(notificationServiceUrl + "/api/notifications", Object.class);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getNotificationById(@PathVariable Long id) {
        return restTemplate.getForEntity(notificationServiceUrl + "/api/notifications/" + id, Object.class);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getUserNotifications(@PathVariable Long userId) {
        return restTemplate.getForEntity(notificationServiceUrl + "/api/notifications/user/" + userId, Object.class);
    }

    @PutMapping("/{id}/read")
    public ResponseEntity<?> markAsRead(@PathVariable Long id) {
        restTemplate.put(notificationServiceUrl + "/api/notifications/" + id + "/read", null);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/read-all")
    public ResponseEntity<?> markAllAsRead() {
        restTemplate.put(notificationServiceUrl + "/api/notifications/read-all", null);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteNotification(@PathVariable Long id) {
        restTemplate.delete(notificationServiceUrl + "/api/notifications/" + id);
        return ResponseEntity.ok().build();
    }
} 