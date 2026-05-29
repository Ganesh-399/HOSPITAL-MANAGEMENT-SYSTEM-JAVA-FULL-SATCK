package com.hospital.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.hospital.model.Notification;

public interface NotificationRepository extends JpaRepository<Notification, Long> {

    List<Notification> findByEmailOrderByCreatedAtDesc(String email);
}
