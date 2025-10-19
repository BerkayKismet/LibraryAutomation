package com.library.notification.controller;

import com.library.notification.dto.NotificationRequest;
import com.library.notification.service.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/notifications")
@RequiredArgsConstructor
public class NotificationController {
    private final NotificationService notificationService;

    @PostMapping
    public ResponseEntity<String> sendNotification(@RequestBody NotificationRequest request) {
        notificationService.sendNotification(request.getTitle(), request.getMessage(), request.getRecipientEmail());
        return ResponseEntity.ok("Bildirim başarıyla gönderildi");
    }
} 