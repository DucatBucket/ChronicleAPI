package com.curtisw.fantasyNotes.controller;

import com.curtisw.fantasyNotes.model.DTOs.LinkSectionDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/entry-link-sections")
public class EntryLinkSectionController {

    @PutMapping("/{entryLinkSectionId}")
    public ResponseEntity<LinkSectionDto> updateEntryLinkSection(@PathVariable Long entryLinkSectionId, @RequestBody LinkSectionDto linkSectionDto) {
        return null;
    }

}
