package com.sch.studentcollaborationhub;

import com.sch.studentcollaborationhub.model.Notification;
import com.sch.studentcollaborationhub.service.NotificationService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

@Controller
public class NotificationController {

    private final NotificationService notificationService;

    public NotificationController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @GetMapping("/notifications")
    public String notifications(Model model) {

        model.addAttribute(
                "notifications",
                notificationService.getAllNotifications()
        );

        return "notifications";
    }

    @PostMapping("/notifications/add")
    public String addNotification(
            @ModelAttribute Notification notification) {

        notificationService.saveNotification(notification);

        return "redirect:/notifications";
    }
}