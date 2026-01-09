package com.infosys.parkease.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private User user;

    @ManyToOne
    private ParkingSlot slot;

    private LocalDateTime bookingTime;

    // ===== GETTERS =====
    public Long getId() {
        return id;
    }

    public User getUser() {
        return user;
    }

    public ParkingSlot getSlot() {
        return slot;
    }

    public LocalDateTime getBookingTime() {
        return bookingTime;
    }

    // ===== SETTERS =====
    public void setId(Long id) {
        this.id = id;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public void setSlot(ParkingSlot slot) {
        this.slot = slot;
    }

    public void setBookingTime(LocalDateTime bookingTime) {
        this.bookingTime = bookingTime;
    }
}
