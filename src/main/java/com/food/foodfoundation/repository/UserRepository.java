package com.food.foodfoundation.repository;

import com.food.foodfoundation.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.List;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
    Optional<User> findByEmailAndPassword(String email, String password);
    long countByRole(String role);
    List<User> findTop10ByOrderByCreatedAtDesc();
}
