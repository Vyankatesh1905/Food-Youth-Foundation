package com.food.foodfoundation.repository;

import com.food.foodfoundation.entity.FoodDonation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FoodDonationRepository extends JpaRepository<FoodDonation, Long> {
}
