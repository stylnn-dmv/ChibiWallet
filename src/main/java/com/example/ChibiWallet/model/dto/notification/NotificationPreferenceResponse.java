package com.example.ChibiWallet.model.dto.notification;


import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class NotificationPreferenceResponse {
    private NotificationType notificationType;
    private boolean enabled;
    private String contactInfo;
}
