package com.food.foodfoundation.controller;

import com.food.foodfoundation.service.NGOService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class NGOController {

    private final NGOService ngoService;

    public NGOController(NGOService ngoService) {
        this.ngoService = ngoService;
    }

    @GetMapping("/ngo/dashboard")
    public String ngoDashboard(Model model, HttpSession session) {
        Long userId = (Long) session.getAttribute("userId");
        if (userId == null || !"NGO".equalsIgnoreCase(String.valueOf(session.getAttribute("userRole")))) {
            return "redirect:/auth/login";
        }
        var donations = ngoService.availableDonationsByNgoUser(userId);
        model.addAttribute("availableDonations", donations);
        model.addAttribute("acceptedCount", donations.stream().filter(d -> "Accepted".equalsIgnoreCase(d.getStatus())).count());
        model.addAttribute("rejectedCount", donations.stream().filter(d -> "Rejected".equalsIgnoreCase(d.getStatus())).count());
        model.addAttribute("currentPage", "ngo-dashboard");
        model.addAttribute("userRole", session.getAttribute("userRole"));
        return "ngo-dashboard";
    }
}
