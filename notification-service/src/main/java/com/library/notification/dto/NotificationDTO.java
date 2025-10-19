package com.library.notification.dto;

import lombok.Data;

@Data
public class NotificationDTO {
    private Long userId;
    private String type;
    private String message;
} 