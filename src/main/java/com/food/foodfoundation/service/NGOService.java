package com.food.foodfoundation.service;

import com.food.foodfoundation.entity.FoodDonation;
import com.food.foodfoundation.entity.NGO;
import com.food.foodfoundation.repository.DonationRepository;
import com.food.foodfoundation.repository.NGORepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class NGOService {
    private final DonationRepository donationRepository;
    private final NGORepository ngoRepository;

    public NGOService(DonationRepository donationRepository, NGORepository ngoRepository) {
        this.donationRepository = donationRepository;
        this.ngoRepository = ngoRepository;
    }

    public List<FoodDonation> availableDonations() {
        return donationRepository.findTop10ByStatusOrderByCreatedAtDesc("Pending");
    }

    public List<FoodDonation> availableDonationsByNgoUser(Long userId) {
        Optional<NGO> ngo = ngoRepository.findByUserId(userId);
        return ngo.map(value -> donationRepository.findByNgoId(value.getId())).orElseGet(this::availableDonations);
    }
}
