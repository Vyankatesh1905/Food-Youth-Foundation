package com.food.foodfoundation.service;

import com.food.foodfoundation.entity.FoodDonation;
import com.food.foodfoundation.repository.DonationRepository;
import com.food.foodfoundation.repository.NGORepository;
import com.food.foodfoundation.repository.VolunteerRepository;
import com.lowagie.text.Document;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class PDFService {
    private final DonationRepository donationRepository;
    private final NGORepository ngoRepository;
    private final VolunteerRepository volunteerRepository;

    public PDFService(DonationRepository donationRepository, NGORepository ngoRepository, VolunteerRepository volunteerRepository) {
        this.donationRepository = donationRepository;
        this.ngoRepository = ngoRepository;
        this.volunteerRepository = volunteerRepository;
    }

    @Async
    public void triggerBackgroundReportTask() {
    }

    public void exportAnalyticsPdf(HttpServletResponse response) throws Exception {
        Document document = new Document();
        PdfWriter.getInstance(document, response.getOutputStream());
        document.open();
        document.add(new Paragraph("Food Youth Foundation Analytics Report"));
        document.add(new Paragraph("Generated Date: " + LocalDateTime.now()));
        document.add(new Paragraph("Total Donations: " + donationRepository.count()));
        document.add(new Paragraph("Total NGOs: " + ngoRepository.count()));
        document.add(new Paragraph("Total Volunteers: " + volunteerRepository.count()));
        document.add(new Paragraph("Analytics Summary: System generated report from live database records."));
        document.add(new Paragraph(" "));
        document.add(new Paragraph("Monthly Report:"));
        for (Object[] row : donationRepository.monthlyDonationStats()) {
            document.add(new Paragraph("Month " + row[0] + ": " + row[1] + " donations"));
        }
        document.add(new Paragraph(" "));
        document.add(new Paragraph("Food Category Analytics:"));
        for (Object[] row : donationRepository.categoryStats()) {
            document.add(new Paragraph(row[0] + ": " + row[1]));
        }
        document.add(new Paragraph(" "));
        document.add(new Paragraph("Indian Cities Distribution:"));
        Map<String, Long> cityDistribution = donationRepository.findAll().stream()
                .collect(Collectors.groupingBy(FoodDonation::getCity, Collectors.counting()));
        for (Map.Entry<String, Long> city : cityDistribution.entrySet()) {
            document.add(new Paragraph(city.getKey() + ": " + city.getValue()));
        }
        document.add(new Paragraph(" "));

        PdfPTable table = new PdfPTable(8);
        table.setWidthPercentage(100f);
        addCell(table, "ID");
        addCell(table, "Donor");
        addCell(table, "Food");
        addCell(table, "Quantity");
        addCell(table, "City");
        addCell(table, "Pickup Date");
        addCell(table, "NGO Preference");
        addCell(table, "Status");
        List<FoodDonation> donations = donationRepository.findTop10ByOrderByCreatedAtDesc();
        for (FoodDonation d : donations) {
            addCell(table, String.valueOf(d.getId()));
            addCell(table, d.getDonorName());
            addCell(table, d.getFoodName());
            addCell(table, String.valueOf(d.getQuantity()));
            addCell(table, d.getCity());
            addCell(table, String.valueOf(d.getPickupDate()));
            addCell(table, d.getNgoPreference());
            addCell(table, d.getStatus());
        }
        document.add(table);
        document.close();
    }

    private void addCell(PdfPTable table, String value) {
        table.addCell(new PdfPCell(new Paragraph(value)));
    }
}
