package com.food.foodfoundation.repository;

import com.food.foodfoundation.entity.PickupAssignment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PickupAssignmentRepository extends JpaRepository<PickupAssignment, Long> {
    List<PickupAssignment> findTop10ByOrderByIdDesc();
    List<PickupAssignment> findByVolunteerId(Long volunteerId);
    List<PickupAssignment> findTop10ByVolunteerIdOrderByIdDesc(Long volunteerId);
}
