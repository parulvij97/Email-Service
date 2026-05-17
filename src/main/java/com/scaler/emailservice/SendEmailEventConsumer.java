package com.scaler.emailservice;

import com.scaler.emailservice.dtos.SendEmailDto;
import com.scaler.emailservice.utils.EmailUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

@Component
public class SendEmailEventConsumer {
    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private EmailUtil emailUtil;

    @KafkaListener(topics= "sendEmail",groupId= "emailService")
    // this annotation will automatically go and talk to kafka pick up the correct topic, pick up the correct consumer group
    // and call this method
    public void handleSendEmailEvent(String message){
        //System.out.println("Sending email: " + message);

        SendEmailDto dto =
                objectMapper.readValue(message, SendEmailDto.class);

        emailUtil.sendEmail(
                dto.getTo(),
                dto.getSubject(),
                dto.getBody()
        );

    }
}
// we can send the email with the username we have configured the app password with not other than that gmail doesn't allow that
