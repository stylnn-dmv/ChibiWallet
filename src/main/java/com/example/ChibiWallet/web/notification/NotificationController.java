package com.example.ChibiWallet.web.notification;


import com.example.ChibiWallet.model.dto.notification.NotificationResponse;
import com.example.ChibiWallet.service.notification.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;

@Controller
@RequestMapping("/notifications")
public class NotificationController {

    private final NotificationService notificationService;
    public NotificationController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @GetMapping
    public ModelAndView getNotifications() {
        return new ModelAndView("notifications");
    }

    @GetMapping("/test")
    ResponseEntity<List<NotificationResponse>> getNotifications(@RequestParam String userId){
        return notificationService.getNotificationsHistory(userId);
    }
}


