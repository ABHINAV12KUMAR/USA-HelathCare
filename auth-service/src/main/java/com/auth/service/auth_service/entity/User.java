package com.auth.service.auth_service.entity;

import jakarta.persistence.*;

public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String username;

    @Column(nullable = false)
    private String password;   // Store BCrypt encoded password

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;
}
