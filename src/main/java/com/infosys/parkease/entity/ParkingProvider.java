package com.infosys.parkease.entity;

import jakarta.persistence.*;

@Entity
public class ParkingProvider {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String parkingName;
    private String location;
    private int totalSlots;

    @OneToOne
    private User user;

    // getters & setters
}
