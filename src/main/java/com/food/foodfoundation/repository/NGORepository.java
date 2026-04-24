package com.food.foodfoundation.repository;

import com.food.foodfoundation.entity.NGO;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface NGORepository extends JpaRepository<NGO, Long> {
    Optional<NGO> findByUserId(Long userId);
}
