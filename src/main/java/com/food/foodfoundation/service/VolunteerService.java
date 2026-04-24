package com.food.foodfoundation.service;

import com.food.foodfoundation.entity.PickupAssignment;
import com.food.foodfoundation.repository.PickupRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VolunteerService {
    private final PickupRepository pickupRepository;

    public VolunteerService(PickupRepository pickupRepository) {
        this.pickupRepository = pickupRepository;
    }

    public List<PickupAssignment> assignedPickups() {
        return pickupRepository.findAll();
    }

    public List<PickupAssignment> assignedPickupsByVolunteer(Long volunteerId) {
        if (volunteerId == null) {
            return assignedPickups();
        }
        return pickupRepository.findByVolunteerId(volunteerId);
    }
}
