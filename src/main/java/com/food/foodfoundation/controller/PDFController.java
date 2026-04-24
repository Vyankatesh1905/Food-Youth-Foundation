package com.food.foodfoundation.controller;

import com.food.foodfoundation.service.PDFService;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PDFController {
    private final PDFService pdfService;

    public PDFController(PDFService pdfService) {
        this.pdfService = pdfService;
    }

    @GetMapping("/admin/export/pdf")
    public void exportPdf(HttpServletResponse response, HttpSession session) throws Exception {
        if (!"ADMIN".equalsIgnoreCase(String.valueOf(session.getAttribute("userRole")))) {
            response.sendRedirect("/auth/login");
            return;
        }
        response.setContentType("application/pdf");
        response.setHeader("Content-Disposition", "attachment; filename=FoodYouthFoundation_Report.pdf");
        pdfService.exportAnalyticsPdf(response);
    }
}
