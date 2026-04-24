package com.food.foodfoundation.service;

import com.food.foodfoundation.repository.DonationRepository;
import com.food.foodfoundation.repository.NGORepository;
import com.food.foodfoundation.repository.UserRepository;
import com.food.foodfoundation.repository.VolunteerRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
@Transactional
public class DashboardService {
    private final DonationRepository donationRepository;
    private final NGORepository ngoRepository;
    private final VolunteerRepository volunteerRepository;
    private final UserRepository userRepository;

    public DashboardService(DonationRepository donationRepository, NGORepository ngoRepository, VolunteerRepository volunteerRepository, UserRepository userRepository) {
        this.donationRepository = donationRepository;
        this.ngoRepository = ngoRepository;
        this.volunteerRepository = volunteerRepository;
        this.userRepository = userRepository;
    }

    public Map<String, Object> donorMetrics() {
        return donorMetricsByUser(null);
    }

    public Map<String, Object> donorMetricsByUser(Long userId) {
        Map<String, Object> data = new HashMap<>();
        long total = userId == null ? totalDonations() : donationRepository.countByUserId(userId);
        long pending = userId == null ? pendingDonations() : donationRepository.countByUserIdAndStatus(userId, "Pending");
        data.put("totalDonations", total);
        data.put("pendingDonations", pending);
        data.put("pendingPickups", pending);
        data.put("ngoCount", ngoCount());
        data.put("ngosConnected", ngoCount());
        data.put("volunteerCount", volunteerCount());
        data.put("foodSavedToday", userId == null ? totalFoodSaved() : totalFoodSavedByUser(userId));
        data.put("recentDonations", userId == null
                ? donationRepository.findTop10ByOrderByCreatedAtDesc()
                : donationRepository.findTop10ByUserIdOrderByCreatedAtDesc(userId));
        data.put("donationRows", data.get("recentDonations"));
        return data;
    }

    public Map<String, Object> adminMetrics() {
        Map<String, Object> data = new HashMap<>();
        data.put("totalDonations", donationRepository.count());
        data.put("totalNgos", ngoRepository.count());
        data.put("totalVolunteers", volunteerRepository.count());
        data.put("foodWasteReduced", totalFoodSaved());
        data.put("pendingDonations", donationRepository.countByStatus("Pending"));
        data.put("recentDonations", donationRepository.findTop10ByOrderByCreatedAtDesc());
        data.put("donorCount", userRepository.countByRole("DONOR"));
        return data;
    }

    public long totalDonations() {
        return donationRepository.count();
    }

    public long pendingDonations() {
        return donationRepository.countByStatus("Pending");
    }

    public long ngoCount() {
        return ngoRepository.count();
    }

    public long volunteerCount() {
        return volunteerRepository.count();
    }

    public long totalFoodSaved() {
        return donationRepository.totalFoodSavedQuantity();
    }

    public long totalFoodSavedByUser(Long userId) {
        return donationRepository.findByUserId(userId).stream()
                .mapToLong(d -> d.getQuantity() == null ? 0 : d.getQuantity())
                .sum();
    }
}
