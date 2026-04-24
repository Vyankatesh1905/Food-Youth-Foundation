package com.food.foodfoundation.service;

import com.food.foodfoundation.entity.Notification;
import com.food.foodfoundation.repository.NotificationRepository;
import jakarta.transaction.Transactional;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class NotificationService {
    private final NotificationRepository notificationRepository;
    private final SimpMessagingTemplate messagingTemplate;

    public NotificationService(NotificationRepository notificationRepository, SimpMessagingTemplate messagingTemplate) {
        this.notificationRepository = notificationRepository;
        this.messagingTemplate = messagingTemplate;
    }

    public List<Notification> latestNotifications() {
        return notificationRepository.findTop10ByOrderByCreatedAtDesc();
    }

    public List<Notification> latestNotificationsForUser(Long userId) {
        if (userId == null) {
            return latestNotifications();
        }
        return notificationRepository.findTop10ByUserIdOrderByCreatedAtDesc(userId);
    }

    public void markAsRead(Long id) {
        notificationRepository.findById(id).ifPresent(n -> {
            n.setReadFlag(true);
            notificationRepository.save(n);
        });
    }

    @Async
    public void sendNotification(String title, String message, String type) {
        sendNotification(title, message, type, null);
    }

    @Async
    public void sendNotification(String title, String message, String type, Long userId) {
        Notification n = new Notification();
        n.setTitle(title);
        n.setMessage(message);
        n.setType(type);
        n.setCreatedAt(LocalDateTime.now());
        n.setReadFlag(false);
        n.setUserId(userId);
        notificationRepository.save(n);
        messagingTemplate.convertAndSend("/topic/notifications", message);
    }
}
