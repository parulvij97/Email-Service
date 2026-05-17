package com.scaler.emailservice.utils;

import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Component;

@Component
public class EmailUtil {

    @Autowired
    private JavaMailSender mailSender;

    public void sendEmail(String to, String subject, String body) {

        /*SimpleMailMessage message = new SimpleMailMessage();

        message.setTo(to);
        message.setSubject(subject);
        message.setText(body);

        mailSender.send(message);*/
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message);
            helper.setFrom("parulvij97@gmail.com", "Pahal Support");
            helper.setTo(to);
            helper.setSubject(subject);
            helper.setText(body);
            helper.setReplyTo("no-reply@pahal.com");
            mailSender.send(message); // we pass here the mimemessage object that is message
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}