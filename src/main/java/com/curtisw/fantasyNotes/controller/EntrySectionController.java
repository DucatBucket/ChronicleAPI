package com.curtisw.fantasyNotes.controller;

import com.curtisw.fantasyNotes.model.DTOs.SectionDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/entry-sections")
public class EntrySectionController {

    @PutMapping("/{entrySectionId}")
    public ResponseEntity<SectionDto> updateEntrySection(@PathVariable Long entrySectionId, @RequestBody SectionDto entrySectionDto) {
        return null;
    }

}
