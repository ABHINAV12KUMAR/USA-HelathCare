package com.auth.service.auth_service.controller;

import com.auth.service.auth_service.model.User;
import com.auth.service.auth_service.repository.UserRepository;
import com.auth.service.auth_service.security.JwtUtil;
import jakarta.validation.Valid;
import lombok.Data;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthController(UserRepository userRepository,
                          PasswordEncoder passwordEncoder,
                          JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    // ---------------------------
    // 1️⃣ USER REGISTRATION
    // ---------------------------
    @PostMapping("/register")
    public String register(@Valid @RequestBody RegisterRequest request) {

        if (userRepository.findByUsername(request.getUsername()).isPresent()) {
            return "❌ Username already exists!";
        }

        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(request.getRole()); // ADMIN / PROVIDER / AGENT

        userRepository.save(user);

        return "✅ User registered successfully!";
    }

    // ---------------------------
    // 2️⃣ USER LOGIN (JWT GENERATION)
    // ---------------------------
    @PostMapping("/login")
    public LoginResponse login(@Valid @RequestBody LoginRequest request) {

        User user = userRepository
                .findByUsername(request.getUsername())
                .orElseThrow(() -> new RuntimeException("❌ Invalid username or password"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("❌ Invalid username or password");
        }

        // create JWT
        String token = jwtUtil.generateToken(user.getUsername(), user.getRole());

        return new LoginResponse("Login Successful", token);
    }

    // ---------------------------
    // Request & Response DTO
    // ---------------------------
    @Data
    static class RegisterRequest {
        private String username;
        private String password;
        private String role;
    }

    @Data
    static class LoginRequest {
        private String username;
        private String password;
    }

    @Data
    static class LoginResponse {
        private String message;
        private String token;

        public LoginResponse(String message, String token) {
            this.message = message;
            this.token = token;
        }
    }
}

