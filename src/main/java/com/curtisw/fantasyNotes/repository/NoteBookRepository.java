package com.curtisw.fantasyNotes.repository;

import com.curtisw.fantasyNotes.model.Entities.NoteBookEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NoteBookRepository extends PagingAndSortingRepository<NoteBookEntity, Long> {
    Iterable<NoteBookEntity> findByUserUserId(Long userId);
    Page<NoteBookEntity> findByUserUserId(Long userId, Pageable pageable);
    NoteBookEntity save(NoteBookEntity notebook);
}
