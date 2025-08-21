package com.nicky.NoteService.infrastructure.drivenAdapter.h2Jpa.repositories;

import com.nicky.NoteService.infrastructure.drivenAdapter.h2Jpa.entities.NoteDBO;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaNoteRepository extends JpaRepository<NoteDBO, Long> {
}
