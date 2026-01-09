package com.infosys.parkease.service;

import com.infosys.parkease.entity.ParkingSlot;
import com.infosys.parkease.repository.ParkingSlotRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SlotService {

    private final ParkingSlotRepository slotRepository;

    public SlotService(ParkingSlotRepository slotRepository) {
        this.slotRepository = slotRepository;
    }

    // Provider adds slot
    public ParkingSlot addSlot(ParkingSlot slot) {
        slot.setStatus("AVAILABLE");
        return slotRepository.save(slot);
    }

    // Driver views available slots
    public List<ParkingSlot> getAvailableSlots() {
        return slotRepository.findByStatus("AVAILABLE");
    }

    public ParkingSlot getSlotById(Long id) {
        return slotRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Slot not found"));
    }

    public void updateSlot(ParkingSlot slot) {
        slotRepository.save(slot);
    }
}
