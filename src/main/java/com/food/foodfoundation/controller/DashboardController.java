package com.food.foodfoundation.controller;

import com.food.foodfoundation.service.DashboardService;
import com.food.foodfoundation.service.NotificationService;
import com.food.foodfoundation.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.Map;

@Controller
public class DashboardController {

    private final DashboardService dashboardService;
    private final NotificationService notificationService;
    private final UserService userService;

    public DashboardController(DashboardService dashboardService, NotificationService notificationService, UserService userService) {
        this.dashboardService = dashboardService;
        this.notificationService = notificationService;
        this.userService = userService;
    }

    @GetMapping("/dashboard")
    public String donorDashboard(Model model, HttpSession session) {
        Long userId = (Long) session.getAttribute("userId");
        String role = String.valueOf(session.getAttribute("userRole"));
        if (userId == null) {
            return "redirect:/auth/login";
        }
        if (!"DONOR".equalsIgnoreCase(role)) {
            return "redirect:" + redirectByRole(role);
        }
        String city = userService.findById(userId).map(u -> u.getCity() == null ? "" : u.getCity()).orElse("");
        Map<String, Object> donorMetrics = dashboardService.donorMetricsByUser(userId);
        model.addAllAttributes(donorMetrics);
        model.addAttribute("notifications", notificationService.latestNotificationsForUser(userId));
        model.addAttribute("currentPage", "dashboard");
        model.addAttribute("userRole", role);
        model.addAttribute("totalDonations", donorMetrics.get("totalDonations"));
        model.addAttribute("pendingDonations", donorMetrics.get("pendingDonations"));
        model.addAttribute("ngoCount", dashboardService.ngoCount());
        model.addAttribute("volunteerCount", dashboardService.volunteerCount());
        model.addAttribute("userCity", city);
        model.addAttribute("ownCityDonations", donorMetrics.get("recentDonations"));
        return "dashboard";
    }

    private String redirectByRole(String role) {
        if ("ADMIN".equalsIgnoreCase(role)) return "/admin/dashboard";
        if ("NGO".equalsIgnoreCase(role)) return "/ngo/dashboard";
        if ("VOLUNTEER".equalsIgnoreCase(role)) return "/volunteer/dashboard";
        return "/dashboard";
    }
}
