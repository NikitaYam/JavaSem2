package spring_lab3_notifications.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import spring_lab3_notifications.demo.service.NotificationManager;

@RestController
public class NotificationController {

    private final NotificationManager notificationManager;

    public NotificationController(NotificationManager notificationManager) {
        this.notificationManager = notificationManager;
    }

    @GetMapping("/notify")
    public String notify(@RequestParam String message,
                         @RequestParam String email,
                         @RequestParam(required = false) String type) {
        if (type != null && !type.isEmpty()) {
            notificationManager.notify(message, email, type);
            return "Уведомление отправлено через сервис: " + type;
        } else {
            notificationManager.notifyAll(message, email);
            return "Уведомление отправлено всем сервисам";
        }
    }
}
