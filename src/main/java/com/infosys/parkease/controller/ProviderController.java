package com.infosys.parkease.controller;

import com.infosys.parkease.entity.ParkingSlot;
import com.infosys.parkease.service.SlotService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/provider")
public class ProviderController {

    private final SlotService slotService;

    public ProviderController(SlotService slotService) {
        this.slotService = slotService;
    }

    // PROVIDER adds parking slot
    @PostMapping("/slots")
    public ParkingSlot addSlot(@RequestBody ParkingSlot slot) {
        return slotService.addSlot(slot);
    }
}
