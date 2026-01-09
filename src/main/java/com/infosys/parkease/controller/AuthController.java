package com.infosys.parkease.controller;

import com.infosys.parkease.dto.LoginRequest;
import com.infosys.parkease.dto.RegisterRequest;
import com.infosys.parkease.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody RegisterRequest request) {
        return ResponseEntity.ok(authService.register(request));
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginRequest request) {

        // Token is generated internally
        authService.login(request);

        // Only success message returned
        return ResponseEntity.ok("Login successful");
    }
}
