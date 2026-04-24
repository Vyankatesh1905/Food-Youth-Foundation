package com.food.foodfoundation.service;

import com.food.foodfoundation.entity.FoodDonation;
import com.food.foodfoundation.repository.DonationRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class DonationService {

    private final DonationRepository donationRepository;

    public DonationService(DonationRepository donationRepository) {
        this.donationRepository = donationRepository;
    }

    public FoodDonation save(FoodDonation donation) {
        if (donation.getStatus() == null || donation.getStatus().isBlank()) {
            donation.setStatus("Pending");
        }
        if (donation.getUserId() == null) {
            donation.setUserId(1L);
        }
        donation.setCreatedAt(LocalDateTime.now());
        return donationRepository.save(donation);
    }

    public List<FoodDonation> getRecentDonations() {
        return donationRepository.findTop10ByOrderByCreatedAtDesc();
    }

    public List<FoodDonation> getAllDonations() {
        return donationRepository.findAll();
    }

    public List<FoodDonation> getDonationHistoryByUser(Long userId) {
        return donationRepository.findByUserId(userId);
    }

    public List<FoodDonation> getDonationsByNgoId(Long ngoId) {
        return donationRepository.findByNgoId(ngoId);
    }

    public List<FoodDonation> getPendingDonations() {
        return donationRepository.findTop10ByStatusOrderByCreatedAtDesc("Pending");
    }
}
