package com.infosys.parkease.service;

import com.infosys.parkease.entity.Booking;
import com.infosys.parkease.entity.ParkingSlot;
import com.infosys.parkease.entity.User;
import com.infosys.parkease.repository.BookingRepository;
import com.infosys.parkease.repository.UserRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final SlotService slotService;
    private final UserRepository userRepository;

    public BookingService(
            BookingRepository bookingRepository,
            SlotService slotService,
            UserRepository userRepository
    ) {
        this.bookingRepository = bookingRepository;
        this.slotService = slotService;
        this.userRepository = userRepository;
    }

    public Booking bookSlot(Long slotId) {

        String email = SecurityContextHolder.getContext()
                .getAuthentication().getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        ParkingSlot slot = slotService.getSlotById(slotId);

        if (!"AVAILABLE".equals(slot.getStatus())) {
            throw new RuntimeException("Slot already booked");
        }

        slot.setStatus("BOOKED");
        slotService.updateSlot(slot);

        Booking booking = new Booking();
        booking.setUser(user);
        booking.setSlot(slot);
        booking.setBookingTime(LocalDateTime.now());

        return bookingRepository.save(booking);
    }
}
