package com.food.foodfoundation.repository;

import com.food.foodfoundation.entity.PickupAssignment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PickupRepository extends JpaRepository<PickupAssignment, Long> {
    List<PickupAssignment> findByVolunteerId(Long volunteerId);
}
