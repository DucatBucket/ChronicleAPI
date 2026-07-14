package com.curtisw.fantasyNotes.service;

import com.curtisw.fantasyNotes.model.Entities.NoteBookEntity;
import com.curtisw.fantasyNotes.repository.NoteBookRepository;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@Service
@AllArgsConstructor(onConstructor = @__(@Autowired))
public class NotebookService {
    private NoteBookRepository notebookRepository;

    public NoteBookEntity createNotebook(NoteBookEntity notebook) {
        notebook.setIsDeleted(false);
        return notebookRepository.save(notebook);
    }

    public List<NoteBookEntity> getNotebooksByUserId(Long userId) {
        return StreamSupport.stream(
                notebookRepository.findByUserUserId(userId).spliterator(),
                false).collect(Collectors.toList());
    }
}
