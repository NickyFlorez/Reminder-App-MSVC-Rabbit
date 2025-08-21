package com.nicky.ReminderService.persistence.repositories;

import com.nicky.ReminderService.persistence.entities.ReminderEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public interface ReminderRepository extends JpaRepository<ReminderEntity, UUID> {

    List<ReminderEntity> findByDueDateBeforeAndSendIsFalse(LocalDateTime date);
}
