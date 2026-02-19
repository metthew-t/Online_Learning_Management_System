package com.lms.controllers;

import com.lms.dto.AuthenticationRequest;
import com.lms.dto.AuthenticationResponse;
import com.lms.dto.RegisterRequest;
import com.lms.security.AuthenticationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthenticationController {

    private final AuthenticationService service;

    @PostMapping("/register")
    public ResponseEntity<AuthenticationResponse> register(
            @RequestBody RegisterRequest request) {
        return ResponseEntity.ok(service.register(request));
    }

    @PostMapping("/authenticate")
    public ResponseEntity<AuthenticationResponse> authenticate(
            @RequestBody AuthenticationRequest request) {
        System.out.println("Authenticating user: " + request.getEmail());
        try {
            return ResponseEntity.ok(service.authenticate(request));
        } catch (Exception e) {
            System.out.println("Authentication failed for " + request.getEmail() + ": " + e.getMessage());
            throw e;
        }
    }
}
