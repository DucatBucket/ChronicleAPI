package com.curtisw.fantasyNotes.model.DTOs;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SectionLinksDto {

    private Long sectionLinkId;

    private LinkSectionDto entryLinkSection;

    private EntryDto entry;

}
