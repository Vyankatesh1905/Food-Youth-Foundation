package com.food.foodfoundation.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "pickup_assignments")
public class PickupAssignment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long donationId;
    private Long volunteerId;
    private String route;
    private String eta;
    private String deliveryStatus;
    private String qrCode;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getDonationId() { return donationId; }
    public void setDonationId(Long donationId) { this.donationId = donationId; }
    public Long getVolunteerId() { return volunteerId; }
    public void setVolunteerId(Long volunteerId) { this.volunteerId = volunteerId; }
    public String getRoute() { return route; }
    public void setRoute(String route) { this.route = route; }
    public String getEta() { return eta; }
    public void setEta(String eta) { this.eta = eta; }
    public String getDeliveryStatus() { return deliveryStatus; }
    public void setDeliveryStatus(String deliveryStatus) { this.deliveryStatus = deliveryStatus; }
    public String getQrCode() { return qrCode; }
    public void setQrCode(String qrCode) { this.qrCode = qrCode; }
}
