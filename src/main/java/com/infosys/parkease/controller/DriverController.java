package com.infosys.parkease.controller;

import com.infosys.parkease.dto.BookingRequest;
import com.infosys.parkease.entity.Booking;
import com.infosys.parkease.entity.ParkingSlot;
import com.infosys.parkease.service.BookingService;
import com.infosys.parkease.service.SlotService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/driver")
public class DriverController {

    private final SlotService slotService;
    private final BookingService bookingService;

    public DriverController(SlotService slotService,
                            BookingService bookingService) {
        this.slotService = slotService;
        this.bookingService = bookingService;
    }

    // DRIVER views available slots
    @GetMapping("/slots")
    public List<ParkingSlot> viewAvailableSlots() {
        return slotService.getAvailableSlots();
    }

    // DRIVER books slot
    @PostMapping("/book")
    public Booking bookSlot(@RequestBody BookingRequest request) {
        return bookingService.bookSlot(request.getSlotId());
    }
}
