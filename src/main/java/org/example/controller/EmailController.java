package org.example.controller;

import io.swagger.v3.oas.annotations.Operation;
import org.example.dto.EmailMessage;
import org.example.service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/email")
public class EmailController {

    private final EmailService emailService;

    @Autowired
    public EmailController(EmailService emailService) {
        this.emailService = emailService;
    }

    @Operation(summary = "Отправка почтового сообщения")
    @PostMapping("/send")
    public void sendMessage(@RequestBody EmailMessage message) {
        emailService.sendSimpleMessage(message.getTo(), message.getSubject(), message.getText());
    }
}
