package com.nicky.NoteService.domain.models.gateway;

import com.nicky.NoteService.domain.models.NoteDomain;

import java.util.List;
import java.util.Optional;

public interface NoteRepositoryGateway {
    List<NoteDomain> findAll();
    Optional<NoteDomain> getById(Long id);
    NoteDomain save(NoteDomain note);
}
