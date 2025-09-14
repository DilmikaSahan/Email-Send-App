package com.EmailApp.EmailApp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.EmailApp.EmailApp.dto.mailDetailDto;

@RestController
@RequestMapping("/api/v1/sendmail")
public class mailController {
    @Autowired
    private JavaMailSender javaMailSender;

    @PostMapping("/send")

    public String sendEmail(@RequestBody mailDetailDto mailDto) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setSubject(mailDto.getSubject());
            message.setTo(mailDto.getToMail());
            message.setFrom("96fc08001@smtp-brevo.com");
            message.setText(mailDto.getMessage());
            javaMailSender.send(message);
            return "Success";

        } catch (Exception ex) {
            return ex.getMessage();
        }
    }
}
