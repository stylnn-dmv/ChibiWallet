package com.example.ChibiWallet.service.notification.client;

import com.example.ChibiWallet.model.dto.notification.NotificationPreferenceResponse;
import com.example.ChibiWallet.model.dto.notification.NotificationRequest;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;

@FeignClient(name = "notification-preference-client",
            url = "${notification-svc-base-url}/preferences")

public interface NotificationPreferenceClient {
    String X_API_KEY = "X-API-Key";

    @PostMapping("/notification-preferences")
    ResponseEntity<NotificationPreferenceResponse> upsertPreference(
            @RequestBody NotificationRequest request,
            @RequestHeader(X_API_KEY) String xApiKey
    );
}
