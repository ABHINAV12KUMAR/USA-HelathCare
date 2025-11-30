package com.notificationservice.service;


import com.notificationservice.dto.EmailRequest;
import com.notificationservice.dto.SmsRequest;
import com.notificationservice.dto.model.NotificationLog;
import com.notificationservice.repository.NotificationLogRepository;
import jakarta.mail.internet.MimeMessage;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class NotificationServiceImpl implements NotificationService {

    private final JavaMailSender mailSender;
    private final NotificationLogRepository logRepo;

    @Value("${spring.mail.username:}")
    private String defaultFrom;

    @Override
    @Transactional
    public void sendEmail(EmailRequest req) {

        NotificationLog log = NotificationLog.builder()
                .type("EMAIL")
                .recipient(req.getTo())
                .subject(req.getSubject())
                .message(req.getBody())
                .createdAt(LocalDateTime.now())
                .status("QUEUED")
                .build();

        if (logRepo != null)
            log = logRepo.save(log);

        try {
            MimeMessage msg = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(msg, false, "UTF-8");

            helper.setTo(req.getTo());
            helper.setSubject(req.getSubject());
            helper.setText(req.getBody(), true);
            helper.setFrom(
                    req.getFrom() != null && !req.getFrom().isBlank()
                            ? req.getFrom()
                            : defaultFrom
            );

            mailSender.send(msg);

            if (logRepo != null) {
                log.setStatus("SENT");
                logRepo.save(log);
            }

        } catch (Exception ex) {

            if (logRepo != null) {
                log.setStatus("FAILED");
                log.setError(ex.getMessage());
                logRepo.save(log);
            }

            throw new RuntimeException("Failed to send email: " + ex.getMessage(), ex);
        }
    }

    @Override
    public void sendSms(SmsRequest req) {

        NotificationLog log = null;

        if (logRepo != null) {
            log = NotificationLog.builder()
                    .type("SMS")
                    .recipient(req.getTo())
                    .message(req.getMessage())
                    .status("SENT")
                    .createdAt(LocalDateTime.now())
                    .build();
            logRepo.save(log);
        }

        System.out.println("SMS SENT → " + req.getTo() + ": " + req.getMessage());
    }
}




