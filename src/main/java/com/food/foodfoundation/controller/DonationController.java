package com.food.foodfoundation.controller;

import com.food.foodfoundation.entity.FoodDonation;
import com.food.foodfoundation.service.DonationService;
import com.food.foodfoundation.service.NotificationService;
import com.food.foodfoundation.service.SocketService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class DonationController {

    private final DonationService donationService;
    private final NotificationService notificationService;
    private final SocketService socketService;

    public DonationController(DonationService donationService, NotificationService notificationService, SocketService socketService) {
        this.donationService = donationService;
        this.notificationService = notificationService;
        this.socketService = socketService;
    }

    @GetMapping("/donate")
    public String donationForm(Model model, HttpSession session) {
        if (!"DONOR".equalsIgnoreCase(String.valueOf(session.getAttribute("userRole")))) {
            return "redirect:/auth/login";
        }
        model.addAttribute("donation", new FoodDonation());
        model.addAttribute("currentPage", "donate");
        model.addAttribute("userRole", session.getAttribute("userRole"));
        return "donate";
    }

    @PostMapping("/donate")
    public String saveDonation(@ModelAttribute FoodDonation donation,
                               @RequestParam(value = "foodImage", required = false) MultipartFile foodImage,
                               HttpSession session,
                               RedirectAttributes redirectAttributes) {
        if (!"DONOR".equalsIgnoreCase(String.valueOf(session.getAttribute("userRole")))) {
            return "redirect:/auth/login";
        }
        Object userId = session.getAttribute("userId");
        if (userId instanceof Long id) {
            donation.setUserId(id);
        }
        if (foodImage != null && !foodImage.isEmpty()) {
            donation.setImagePath(foodImage.getOriginalFilename());
        }
        FoodDonation saved = donationService.save(donation);
        notificationService.sendNotification("New Donation", "Donation #" + saved.getId() + " added", "DONATION", saved.getUserId());
        socketService.broadcastDonation("Donation #" + saved.getId() + " added");
        redirectAttributes.addFlashAttribute("successMessage", "Donation submitted successfully.");
        return "redirect:/dashboard";
    }

    @GetMapping("/success")
    public String successPage() {
        return "success";
    }
}
