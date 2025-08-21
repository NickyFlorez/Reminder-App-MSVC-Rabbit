package com.nicky.NoteService.infrastructure.entryPoints.rest.controller;

import com.nicky.NoteService.domain.models.NoteDomain;
import com.nicky.NoteService.domain.useCases.NoteUseCase;
import com.nicky.NoteService.infrastructure.rabbit.Publisher;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@AllArgsConstructor

@RestController
@RequestMapping("/api/v1/note")
public class NoteController {

    private final NoteUseCase noteUseCase;
    private final Publisher publisher;

    @GetMapping
    public ResponseEntity<?> findAllNotes(){
        return ResponseEntity.ok(noteUseCase.findAllNotes());
    }

    @PostMapping
    public ResponseEntity<?> createNote(@RequestBody NoteDomain note){
        NoteDomain noteResponse = this.noteUseCase.createNote(note);
        this.publisher.send(noteResponse);
        return ResponseEntity.status(HttpStatus.CREATED).body(noteResponse);
    }
}
