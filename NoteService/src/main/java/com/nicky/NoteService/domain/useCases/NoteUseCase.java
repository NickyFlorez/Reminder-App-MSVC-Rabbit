package com.nicky.NoteService.domain.useCases;

import com.nicky.NoteService.domain.models.NoteDomain;
import com.nicky.NoteService.domain.models.gateway.NoteRepositoryGateway;
import lombok.AllArgsConstructor;

import java.util.List;
import java.util.Optional;

@AllArgsConstructor
public class NoteUseCase {

    private final NoteRepositoryGateway noteRepositoryGateway;

    public List<NoteDomain> findAllNotes(){
        return this.noteRepositoryGateway.findAll();
    }

    public Optional<NoteDomain> findNoteById(Long noteId){
        return this.noteRepositoryGateway.getById(noteId);
    }

    public NoteDomain createNote(NoteDomain note){
        return this.noteRepositoryGateway.save(note);
    }
}
