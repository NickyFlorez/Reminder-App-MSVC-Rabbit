package com.nicky.ReminderService.rabbitMq;

import com.nicky.ReminderService.data.NoteReminderDTO;
import com.nicky.ReminderService.persistence.repositories.ReminderRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

@AllArgsConstructor

@Component
@Slf4j
public class Consumer {

    private final ReminderRepository reminderRepository;

    @RabbitListener(queues = {"${rabbitmq.queues.reminder-name}"})
    public void receive(@Payload NoteReminderDTO reminderDTO){
        reminderDTO.setSend(false);
        this.reminderRepository.save(reminderDTO.toEntity());
        log.info("Reminder saved successfully");

        makeSlow();
    }


    private void makeSlow(){
        try{
            Thread.sleep(5000);
        }catch (InterruptedException e){
            // TODO -> Auto-generated catch block
            e.printStackTrace();
        }
    }
}
