package com.food.foodfoundation.controller;

import com.food.foodfoundation.entity.User;
import com.food.foodfoundation.service.AuthService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @GetMapping("/auth/login")
    public String loginPage(HttpSession session) {
        if (session.getAttribute("userId") != null) {
            Object role = session.getAttribute("userRole");
            return "redirect:" + dashboardRouteForRole(role == null ? "DONOR" : String.valueOf(role));
        }
        return "login";
    }

    @GetMapping("/auth/register")
    public String registerPage() {
        return "register";
    }

    @GetMapping("/auth/forgot-password")
    public String forgotPasswordPage() {
        return "forgot-password";
    }

    @PostMapping("/auth/register")
    public String register(@ModelAttribute User user, RedirectAttributes redirectAttributes) {
        if (user.getRole() == null || user.getRole().isBlank()) {
            user.setRole("DONOR");
        }
        authService.register(user);
        redirectAttributes.addFlashAttribute("successMessage", "Registration successful. Please login.");
        return "redirect:/auth/login";
    }

    @PostMapping("/auth/login")
    public String login(@RequestParam("email") String email,
                        @RequestParam("password") String password,
                        HttpSession session,
                        RedirectAttributes redirectAttributes) {
        return authService.authenticate(email, password)
                .map(user -> {
                    session.setAttribute("userId", user.getId());
                    session.setAttribute("userRole", user.getRole());
                    session.setAttribute("userName", user.getFullName());
                    return "redirect:" + dashboardRouteForRole(user.getRole());
                })
                .orElseGet(() -> {
                    redirectAttributes.addFlashAttribute("errorMessage", "Invalid email or password.");
                    return "redirect:/auth/login";
                });
    }

    private String dashboardRouteForRole(String role) {
        if ("ADMIN".equalsIgnoreCase(role)) {
            return "/admin/dashboard";
        }
        if ("NGO".equalsIgnoreCase(role)) {
            return "/ngo/dashboard";
        }
        if ("VOLUNTEER".equalsIgnoreCase(role)) {
            return "/volunteer/dashboard";
        }
        return "/dashboard";
    }
}
