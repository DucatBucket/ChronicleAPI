package com.curtisw.fantasyNotes.service;

import com.curtisw.fantasyNotes.model.Entities.EntryEntity;
import com.curtisw.fantasyNotes.repository.EntryRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@Service
public class EntryService {

    private EntryRepository entryRepository;

    public List<EntryEntity> findEntriesByNotebookId(Long notebookId) {
        return StreamSupport.stream(
                this.entryRepository.findByNotebookNotebookId(notebookId).spliterator(),
                false).collect(Collectors.toList());
    }
}
