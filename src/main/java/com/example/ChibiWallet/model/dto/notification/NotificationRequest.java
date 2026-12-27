package com.example.ChibiWallet.model.dto.notification;


import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class NotificationRequest {

    private String userId;
    private String subject;
    private String body;
}
