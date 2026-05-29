package com.backend.ApplicationDemo.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {
    @Autowired
    private JavaMailSender mailSender;

    public void sendMail(String toEmail, String userName) {

        SimpleMailMessage message = new SimpleMailMessage();

        message.setTo(toEmail);
        message.setSubject("Welcome to LearnHub");
        message.setText(
                "Hi " + userName +
                        ",\n\nRegistration Successful 🎉\nWelcome to LearnHub!"
        );

        mailSender.send(message);
    }
}
