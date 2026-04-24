package com.food.foodfoundation.repository;

import com.food.foodfoundation.entity.Notification;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface NotificationRepository extends JpaRepository<Notification, Long> {
    List<Notification> findTop10ByOrderByCreatedAtDesc();
    List<Notification> findTop10ByUserIdOrderByCreatedAtDesc(Long userId);
}
