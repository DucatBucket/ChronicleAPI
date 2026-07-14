package com.curtisw.fantasyNotes.repository;

import com.curtisw.fantasyNotes.model.Entities.EntryEntity;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EntryRepository extends CrudRepository<EntryEntity, Long> {
    Iterable<EntryEntity> findByNotebookNotebookId(Long notebookId);
}
