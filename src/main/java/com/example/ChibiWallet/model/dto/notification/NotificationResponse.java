package com.example.ChibiWallet.model.dto.notification;


import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Builder
@Data
public class NotificationResponse {

    private String subject;
    private LocalDateTime createdOn;
    private NotificationStatus status;
    private NotificationType type;
}
