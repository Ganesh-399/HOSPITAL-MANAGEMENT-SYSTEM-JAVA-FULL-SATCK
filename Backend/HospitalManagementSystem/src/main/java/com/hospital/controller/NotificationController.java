package com.hospital.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import com.hospital.model.Notification;
import com.hospital.service.NotificationService;

@RestController
@RequestMapping("/api/notifications")
@CrossOrigin(origins = "http://localhost:5173")
public class NotificationController {

    private final NotificationService service;

    public NotificationController(NotificationService service) {
        this.service = service;
    }

    /* ================= GET MY NOTIFICATIONS ================= */
    @GetMapping
    public ResponseEntity<List<Notification>> myNotifications() {

        Authentication auth = SecurityContextHolder
                .getContext()
                .getAuthentication();

        if (auth == null || auth.getName() == null) {
            return ResponseEntity.status(401).build();
        }

        String email = auth.getName();

        // 🔍 DEBUG LOG (keep for now)
        System.out.println("🔔 Fetch notifications for user: " + email);

        List<Notification> notifications =
                service.getMyNotifications(email);

        return ResponseEntity.ok(notifications);
    }

    /* ================= MARK AS READ ================= */
    @PutMapping("/{id}/read")
    public ResponseEntity<Void> markRead(@PathVariable Long id) {

        service.markAsRead(id);

        return ResponseEntity.ok().build();
    }

    /* ================= DELETE NOTIFICATION ================= */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteNotification(@PathVariable Long id) {

        service.deleteNotification(id);

        return ResponseEntity.ok().build();
    }
}
