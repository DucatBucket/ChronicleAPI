package com.curtisw.fantasyNotes.controller;

import com.curtisw.fantasyNotes.mapper.Mapper;
import com.curtisw.fantasyNotes.model.DTOs.CompositeDTOs.EntryInfoDto;
import com.curtisw.fantasyNotes.model.DTOs.EntryDto;
import com.curtisw.fantasyNotes.model.Entities.EntryEntity;
import com.curtisw.fantasyNotes.service.EntryService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/entries")
@AllArgsConstructor
public class EntryController {

    private EntryService entryService;

    private Mapper<EntryEntity, EntryDto> entryMapper;

    @GetMapping
    public ResponseEntity<List<EntryDto>> getNotebookEntries(@PathVariable Long notebookId) {
        List<EntryDto> entries = this.entryService.findEntriesByNotebookId(notebookId).stream()
                .map(entryMapper::mapTo)
                .toList();
        return ResponseEntity.ok(entries);
    }

    @GetMapping
    public ResponseEntity<List<EntryDto>> getNotebookEntriesByType(@PathVariable Long notebookId, @PathVariable Long typeId) {
        return null;
    }

    @GetMapping("/{entryId}")
    public ResponseEntity<EntryDto> getEntryById(@PathVariable Long entryId) {
        return null;
    }

    @PostMapping
    public ResponseEntity<EntryDto> createEntry(@RequestBody EntryDto entryDto) {
        return null;
    }

    @PutMapping("/{entryId}")
    public ResponseEntity<EntryDto> updateEntry(@PathVariable Long entryId, @RequestBody EntryDto entryDto) {
        return null;
    }

    @DeleteMapping("/{entryId}")
    public ResponseEntity<Void> deleteEntry(@PathVariable Long entryId) {
        return null;
    }

}
