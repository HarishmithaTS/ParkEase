package com.infosys.parkease.entity;

import jakarta.persistence.*;

@Entity
public class ParkingSlot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String slotNumber;
    private String status; // AVAILABLE / BOOKED

    @ManyToOne
    private ParkingProvider provider;

    // ===== GETTERS =====
    public Long getId() {
        return id;
    }

    public String getSlotNumber() {
        return slotNumber;
    }

    public String getStatus() {
        return status;
    }

    public ParkingProvider getProvider() {
        return provider;
    }

    // ===== SETTERS =====
    public void setId(Long id) {
        this.id = id;
    }

    public void setSlotNumber(String slotNumber) {
        this.slotNumber = slotNumber;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setProvider(ParkingProvider provider) {
        this.provider = provider;
    }
}
