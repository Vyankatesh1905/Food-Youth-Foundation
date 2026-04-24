package com.food.foodfoundation.controller;

import com.food.foodfoundation.service.AnalyticsService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class AnalyticsController {
    private final AnalyticsService analyticsService;

    public AnalyticsController(AnalyticsService analyticsService) {
        this.analyticsService = analyticsService;
    }

    @GetMapping("/api/chart/monthly")
    @ResponseBody
    public Object monthly() {
        return analyticsService.analyticsData().get("monthly");
    }

    @GetMapping("/api/chart/category")
    @ResponseBody
    public Object category() {
        return analyticsService.analyticsData().get("category");
    }

    @GetMapping("/analytics")
    public String analyticsPage(Model model, HttpSession session) {
        if (session.getAttribute("userId") == null) {
            return "redirect:/auth/login";
        }
        model.addAttribute("analyticsData", analyticsService.analyticsData());
        model.addAttribute("currentPage", "analytics");
        model.addAttribute("userRole", session.getAttribute("userRole"));
        return "analytics";
    }
}
