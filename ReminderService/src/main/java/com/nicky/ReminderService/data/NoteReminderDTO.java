package com.nicky.ReminderService.data;

import com.nicky.ReminderService.persistence.entities.ReminderEntity;
import lombok.*;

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

    public ReminderEntity toEntity(){
        return ReminderEntity.builder()
                .name(getName())
                .description(getDescription())
                .dueDate(getDueDate())
                .send(getSend())
                .build();
    }
}
