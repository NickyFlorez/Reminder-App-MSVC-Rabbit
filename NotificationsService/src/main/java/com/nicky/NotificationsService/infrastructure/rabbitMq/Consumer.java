package com.nicky.NotificationsService.infrastructure.rabbitMq;

import com.nicky.NotificationsService.infrastructure.rabbitMq.dto.NoteReminderDTO;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

@Slf4j
@AllArgsConstructor

@Component
public class Consumer {

    @RabbitListener(queues = {"${rabbitmq.queues.notification-name}"})
    public void receive(@Payload NoteReminderDTO note){
        log.info("Note received on notifications = {}", note);
    }
}
