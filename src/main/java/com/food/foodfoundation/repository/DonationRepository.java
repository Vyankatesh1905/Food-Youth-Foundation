package com.food.foodfoundation.repository;

import com.food.foodfoundation.entity.FoodDonation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface DonationRepository extends JpaRepository<FoodDonation, Long> {
    long countByStatus(String status);

    @Query("SELECT MONTH(d.createdAt), COUNT(d) FROM FoodDonation d GROUP BY MONTH(d.createdAt)")
    List<Object[]> monthlyDonationStats();

    @Query("SELECT d.foodType, COUNT(d) FROM FoodDonation d GROUP BY d.foodType")
    List<Object[]> categoryStats();

    @Query("SELECT COALESCE(SUM(d.quantity), 0) FROM FoodDonation d")
    long totalFoodSavedQuantity();

    List<FoodDonation> findTop10ByOrderByCreatedAtDesc();

    List<FoodDonation> findByUserId(Long userId);
    List<FoodDonation> findByNgoId(Long ngoId);

    List<FoodDonation> findTop10ByStatusOrderByCreatedAtDesc(String status);
    List<FoodDonation> findTop10ByUserIdOrderByCreatedAtDesc(Long userId);
    long countByUserId(Long userId);
    long countByUserIdAndStatus(Long userId, String status);
    long countByCityAndUserId(String city, Long userId);
}
