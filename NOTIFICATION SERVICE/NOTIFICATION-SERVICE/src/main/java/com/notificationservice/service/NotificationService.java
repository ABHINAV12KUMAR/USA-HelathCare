package com.notificationservice.service;


import com.notificationservice.dto.EmailRequest;
import com.notificationservice.dto.SmsRequest;

public interface NotificationService {
    void sendEmail(EmailRequest request);
    void sendSms(SmsRequest request);
}
