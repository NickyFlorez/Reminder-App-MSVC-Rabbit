package com.nicky.ReminderService.service;

import com.nicky.ReminderService.persistence.entities.ReminderEntity;
import com.nicky.ReminderService.persistence.repositories.ReminderRepository;
import com.nicky.ReminderService.rabbitMq.Publisher;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@AllArgsConstructor

@Service
public class ReminderService {

    private final ReminderRepository reminderRepository;
    private final Publisher publisher;

    @Scheduled(fixedDelay = 60000)
    public void searchReminderToNotify(){
        List<ReminderEntity> list = this.reminderRepository.findByDueDateBeforeAndSendIsFalse(LocalDateTime.now());

        log.info(list.toString());
        for(ReminderEntity reminder : list){
            this.publisher.send(reminder);
            reminder.setSend(true);
            this.reminderRepository.save(reminder);
        }
    }
}
