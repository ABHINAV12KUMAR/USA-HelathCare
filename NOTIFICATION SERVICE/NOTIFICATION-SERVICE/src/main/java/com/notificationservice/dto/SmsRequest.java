package com.notificationservice.dto;


import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class SmsRequest {
    @NotBlank
    private String to;        // phone number E.164 recommended
    @NotBlank
    private String message;
}

