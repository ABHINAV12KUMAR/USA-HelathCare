package com.notificationservice.controller;


import com.notificationservice.dto.EmailRequest;
import com.notificationservice.dto.SmsRequest;
import com.notificationservice.service.NotificationService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/notify")
public class NotificationController {

    private final NotificationService service;

    public NotificationController(NotificationService service) {
        this.service = service;
    }

    @PostMapping("/email")
    public ResponseEntity<String> sendEmail(@Valid @RequestBody EmailRequest req) {
        service.sendEmail(req);
        return ResponseEntity.ok("Email queued/sent");
    }

    @PostMapping("/sms")
    public ResponseEntity<String> sendSms(@Valid @RequestBody SmsRequest req) {
        service.sendSms(req);
        return ResponseEntity.ok("SMS queued/sent");
    }
}
