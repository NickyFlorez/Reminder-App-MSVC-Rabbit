package com.nicky.ReminderService.rabbitMq;

import lombok.AllArgsConstructor;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.rabbit.annotation.EnableRabbit;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@AllArgsConstructor

@Component
@EnableRabbit
public class Publisher {

    private final RabbitTemplate rabbitTemplate;
    private final Queue queue;

    public void send(Object data){
        this.rabbitTemplate.convertAndSend(queue.getName(), data);
    }
}
