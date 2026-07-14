package com.curtisw.fantasyNotes.model.DTOs.CompositeDTOs;

import com.curtisw.fantasyNotes.model.DTOs.LinkSectionDto;
import com.curtisw.fantasyNotes.model.DTOs.SectionLinksDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class EntryLinkSectionInfoDto {

    private LinkSectionDto entryLinkSection;

    private List<SectionLinksDto> sectionLinks;

}
