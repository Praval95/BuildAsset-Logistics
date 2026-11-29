
package com.example.notification;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    private final NotificationRepository repository;

    public NotificationService(NotificationRepository repository) {
        this.repository = repository;
    }

    public Notification saveNotification(Notification notification) {

        if (notification.getCreatedAt() == null) {
            notification.setCreatedAt(LocalDateTime.now());
        }

        if (notification.getStatus() == null) {
            notification.setStatus("PENDING");
        }

        return repository.save(notification);
    }

    public List<Notification> getAllNotifications() {
        return repository.findAll();
    }

    public Notification getNotificationById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Notification updateNotification(Long id, Notification notification) {

        Notification existing = getNotificationById(id);

        if (existing == null) {
            return null;
        }

        existing.setRecipient(notification.getRecipient());
        existing.setMessage(notification.getMessage());
        existing.setNotificationType(notification.getNotificationType());
        existing.setStatus(notification.getStatus());

        return repository.save(existing);
    }

    public void deleteNotification(Long id) {
        repository.deleteById(id);
    }
}
