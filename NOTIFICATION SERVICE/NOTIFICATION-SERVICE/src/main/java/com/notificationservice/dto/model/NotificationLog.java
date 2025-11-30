package com.notificationservice.dto.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "notification_log")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NotificationLog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String type; // EMAIL / SMS
    private String recipient;
    private String subject;

    @Column(length = 4096)
    private String message;

    private String status; // SENT, FAILED, QUEUED

    private String error;

    private LocalDateTime createdAt;
}
