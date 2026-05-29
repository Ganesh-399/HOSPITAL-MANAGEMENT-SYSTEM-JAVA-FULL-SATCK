package com.hospital.service;

import java.util.List;
import org.springframework.stereotype.Service;

import com.hospital.model.Notification;
import com.hospital.repository.NotificationRepository;

@Service
public class NotificationService {

    private final NotificationRepository repo;

    public NotificationService(NotificationRepository repo) {
        this.repo = repo;
    }

    public void notifyUser(String email, String message) {
        Notification n = new Notification();
        n.setEmail(email);
        n.setMessage(message);
        n.setRead(false);
        repo.save(n);
    }

    public List<Notification> getMyNotifications(String email) {
        return repo.findByEmailOrderByCreatedAtDesc(email);
    }

    public void markAsRead(Long id) {
        Notification n = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Notification not found"));
        n.setRead(true);
        repo.save(n);
    }

    public void deleteNotification(Long id) {
        repo.deleteById(id);
    }
}
