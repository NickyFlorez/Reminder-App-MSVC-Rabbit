package com.nicky.NotificationsService.infrastructure.rabbitMq.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.ToString;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@AllArgsConstructor
@Builder

@ToString
public class NoteReminderDTO {

    private UUID id;
    private String name;
    private String description;
    private LocalDateTime dueDate;
    private Boolean send;
}
