package com.food.foodfoundation.service;

import com.food.foodfoundation.repository.DonationRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
@Transactional
public class AnalyticsService {
    private final DonationRepository donationRepository;

    public AnalyticsService(DonationRepository donationRepository) {
        this.donationRepository = donationRepository;
    }

    public Map<String, Object> analyticsData() {
        Map<String, Object> map = new HashMap<>();
        map.put("monthly", donationRepository.monthlyDonationStats());
        map.put("category", donationRepository.categoryStats());
        return map;
    }
}
