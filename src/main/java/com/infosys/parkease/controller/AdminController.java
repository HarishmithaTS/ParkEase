package com.infosys.parkease.controller;

import com.infosys.parkease.entity.User;
import com.infosys.parkease.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private UserRepository userRepository;

    // ✅ Admin dashboard with admin details
    @GetMapping("/dashboard")
    public User adminDashboard(Authentication authentication) {

        // get logged-in admin email from Spring Security
        String email = authentication.getName();

        // fetch admin details from DB
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Admin not found"));
    }
}
