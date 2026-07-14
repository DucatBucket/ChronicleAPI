package com.curtisw.fantasyNotes.controller;

import com.curtisw.fantasyNotes.mapper.impl.NotebookMapper;
import com.curtisw.fantasyNotes.model.DTOs.CompositeDTOs.NotebookInfoDto;
import com.curtisw.fantasyNotes.model.DTOs.NotebookDto;
import com.curtisw.fantasyNotes.model.Entities.NoteBookEntity;
import com.curtisw.fantasyNotes.service.NotebookService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/notebooks")
@AllArgsConstructor(onConstructor = @__(@Autowired))
public class NotebookController {
    private NotebookService notebookService;
    private NotebookMapper notebookMapper;

    @GetMapping("/{notebookId}")
    public ResponseEntity<NotebookDto> getNotebookById(@PathVariable Long notebookId) {
        return null;
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<NotebookDto>> getNotebooksByUserId(@PathVariable Long userId) {
        List<NotebookDto> notebooks = notebookService.getNotebooksByUserId(userId).stream()
                .map(notebookMapper::mapTo)
                .toList();
        return ResponseEntity.ok(notebooks);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<NotebookInfoDto>> getNotebookInfoByUSerId(@PathVariable Long userId) {

        return null;
    }


    @PostMapping
    public ResponseEntity<NotebookDto> createNotebook(@RequestBody NotebookDto notebookDto) {
        NoteBookEntity notebook = notebookMapper.mapFrom(notebookDto);
        NoteBookEntity created = notebookService.createNotebook(notebook);
        return new ResponseEntity<>(notebookMapper.mapTo(created), HttpStatus.CREATED);
    }

    @PutMapping("/{notebookId}")
    public ResponseEntity<NotebookDto> updateNotebook(@PathVariable Long notebookId, @RequestBody NotebookDto notebookDto) {
        return null;
    }

    @DeleteMapping("/{notebookId}")
    public ResponseEntity<Void> deleteNotebook(@PathVariable Long notebookId) {
        return null;
    }

}
