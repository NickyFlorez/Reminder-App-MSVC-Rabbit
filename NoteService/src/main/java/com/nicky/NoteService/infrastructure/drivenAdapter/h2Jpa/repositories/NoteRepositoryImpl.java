package com.nicky.NoteService.infrastructure.drivenAdapter.h2Jpa.repositories;

import com.nicky.NoteService.domain.models.NoteDomain;
import com.nicky.NoteService.domain.models.gateway.NoteRepositoryGateway;
import com.nicky.NoteService.infrastructure.drivenAdapter.h2Jpa.entities.NoteDBO;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@AllArgsConstructor

@Service
public class NoteRepositoryImpl implements NoteRepositoryGateway {

    private final JpaNoteRepository noteRepository;

    @Override
    public List<NoteDomain> findAll() {
        return noteRepository.findAll()
                .stream()
                .map(NoteDBO::toDomain)
                .toList();
    }

    @Override
    public Optional<NoteDomain> getById(Long id) {
        return noteRepository.findById(id)
                .map(NoteDBO::toDomain);
    }

    @Override
    public NoteDomain save(NoteDomain note) {
        return noteRepository.save(NoteDBO.fromDomain(note)).toDomain();
    }
}
