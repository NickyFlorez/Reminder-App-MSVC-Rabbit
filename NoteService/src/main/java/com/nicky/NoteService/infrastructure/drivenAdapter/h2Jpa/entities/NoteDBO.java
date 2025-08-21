package com.nicky.NoteService.infrastructure.drivenAdapter.h2Jpa.entities;

import com.nicky.NoteService.domain.models.NoteDomain;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

@Entity
public class NoteDBO {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    private String name;
    private String description;
    private LocalDateTime dueDate;

    public static NoteDBO fromDomain(NoteDomain noteDomain){
        return NoteDBO.builder()
                .id(noteDomain.getId())
                .name(noteDomain.getName())
                .description(noteDomain.getDescription())
                .dueDate(noteDomain.getDueDate())
                .build();
    }

    public NoteDomain toDomain(){
        return new NoteDomain(
                getId(),
                getName(),
                getDescription(),
                getDueDate()
        );
    }
}
