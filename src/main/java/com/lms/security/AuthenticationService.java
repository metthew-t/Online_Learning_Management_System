package com.lms.security;

import java.util.Optional;

import com.lms.dto.AuthenticationRequest;
import com.lms.dto.AuthenticationResponse;
import com.lms.dto.RegisterRequest;
import com.lms.entities.Instructor;
import com.lms.entities.Role;
import com.lms.entities.Student;
import com.lms.entities.User;
import com.lms.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthenticationService {
    private final UserRepository repository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    public AuthenticationResponse register(RegisterRequest request) {
        String email = request.getEmail() != null ? request.getEmail().trim().toLowerCase() : null;
        System.out.println("Attempting to register user: " + email);
        if (repository.findByEmail(email).isPresent()) {
            System.out.println("Registration failed: Email already in use - " + email);
            throw new RuntimeException("Email already in use");
        }

        User user;
        if (request.getRole() == Role.ROLE_INSTRUCTOR) {
            user = new Instructor();
        } else {
            user = new Student();
        }

        user.setName(request.getName());
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(request.getRole());

        // If userId is empty or null, set to null to avoid unique constraint violation
        // for multiple empty strings
        String userId = request.getUserId();
        user.setUserId(userId != null && !userId.isBlank() ? userId : null);

        repository.save(user);
        var jwtToken = jwtService.generateToken(user);
        return AuthenticationResponse.builder()
                .token(jwtToken)
                .role(user.getRole().name())
                .name(user.getName())
                .build();
    }

    public AuthenticationResponse authenticate(AuthenticationRequest request) {
        String email = request.getEmail() != null ? request.getEmail().trim().toLowerCase() : null;
        System.out.println("Authenticating user: " + email);
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            email,
                            request.getPassword()));
        } catch (Exception e) {
            System.out.println("Authentication failed for " + email + ": " + e.getMessage());
            throw e;
        }
        var user = repository.findByEmail(email)
                .orElseThrow(() -> {
                    System.out.println("User not found after successful authentication manager check: " + email);
                    return new RuntimeException("User not found");
                });
        System.out.println("Authentication successful for: " + email);
        var jwtToken = jwtService.generateToken(user);
        return AuthenticationResponse.builder()
                .token(jwtToken)
                .role(user.getRole().name())
                .name(user.getName())
                .build();
    }
}
