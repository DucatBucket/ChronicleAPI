package com.curtisw.fantasyNotes.model.DTOs;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class LinkSectionDto {

    private Long entrySectionId;

    private EntryDto entry;

    private TypeSectionDto typeSection;

    private EntryTypeDto EntryType;

    private String name;

    private int position;

    private Boolean isDeleted;

}
