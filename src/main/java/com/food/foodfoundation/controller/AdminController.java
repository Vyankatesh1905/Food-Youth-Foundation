package com.food.foodfoundation.controller;

import com.food.foodfoundation.service.AnalyticsService;
import com.food.foodfoundation.service.DashboardService;
import com.food.foodfoundation.service.NotificationService;
import com.food.foodfoundation.service.UserService;
import com.food.foodfoundation.service.DonationService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AdminController {

    private final DashboardService dashboardService;
    private final AnalyticsService analyticsService;
    private final NotificationService notificationService;
    private final UserService userService;
    private final DonationService donationService;

    public AdminController(DashboardService dashboardService, AnalyticsService analyticsService, NotificationService notificationService, UserService userService, DonationService donationService) {
        this.dashboardService = dashboardService;
        this.analyticsService = analyticsService;
        this.notificationService = notificationService;
        this.userService = userService;
        this.donationService = donationService;
    }

    @GetMapping("/admin/dashboard")
    public String adminDashboard(Model model, HttpSession session) {
        if (!"ADMIN".equalsIgnoreCase(String.valueOf(session.getAttribute("userRole")))) {
            return "redirect:/auth/login";
        }
        model.addAllAttributes(dashboardService.adminMetrics());
        model.addAttribute("analyticsData", analyticsService.analyticsData());
        model.addAttribute("notifications", notificationService.latestNotifications());
        model.addAttribute("currentPage", "admin-dashboard");
        model.addAttribute("userRole", session.getAttribute("userRole"));
        return "admin-dashboard";
    }

    @GetMapping("/admin/manage-users")
    public String manageUsers(Model model, HttpSession session) {
        if (!"ADMIN".equalsIgnoreCase(String.valueOf(session.getAttribute("userRole")))) {
            return "redirect:/auth/login";
        }
        model.addAttribute("users", userService.findAllUsers());
        model.addAttribute("currentPage", "manage-users");
        model.addAttribute("userRole", session.getAttribute("userRole"));
        return "manage-users";
    }

    @GetMapping("/admin/manage-donations")
    public String manageDonations(Model model, HttpSession session) {
        if (!"ADMIN".equalsIgnoreCase(String.valueOf(session.getAttribute("userRole")))) {
            return "redirect:/auth/login";
        }
        model.addAttribute("donations", donationService.getAllDonations());
        model.addAttribute("currentPage", "manage-donations");
        model.addAttribute("userRole", session.getAttribute("userRole"));
        return "manage-donations";
    }
}
