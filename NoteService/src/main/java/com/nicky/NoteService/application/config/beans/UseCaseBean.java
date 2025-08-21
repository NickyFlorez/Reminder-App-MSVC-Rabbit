package com.nicky.NoteService.application.config.beans;

import com.nicky.NoteService.domain.useCases.NoteUseCase;
import com.nicky.NoteService.infrastructure.drivenAdapter.h2Jpa.repositories.NoteRepositoryImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UseCaseBean {

    @Bean
    public NoteUseCase noteUseCase(NoteRepositoryImpl noteRepository){
        return new NoteUseCase(noteRepository);
    }
}
