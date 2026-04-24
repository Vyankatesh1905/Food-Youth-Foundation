package com.food.foodfoundation.controller;

import com.food.foodfoundation.service.VolunteerService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class VolunteerController {

    private final VolunteerService volunteerService;

    public VolunteerController(VolunteerService volunteerService) {
        this.volunteerService = volunteerService;
    }

    @GetMapping("/volunteer/dashboard")
    public String volunteerDashboard(Model model, HttpSession session) {
        Long userId = (Long) session.getAttribute("userId");
        if (userId == null || !"VOLUNTEER".equalsIgnoreCase(String.valueOf(session.getAttribute("userRole")))) {
            return "redirect:/auth/login";
        }
        model.addAttribute("assignedPickups", volunteerService.assignedPickupsByVolunteer(userId));
        model.addAttribute("currentPage", "volunteer-dashboard");
        model.addAttribute("userRole", session.getAttribute("userRole"));
        return "volunteer-dashboard";
    }
}
