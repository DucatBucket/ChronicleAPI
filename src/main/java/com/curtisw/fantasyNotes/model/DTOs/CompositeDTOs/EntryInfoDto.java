package com.curtisw.fantasyNotes.model.DTOs.CompositeDTOs;

import com.curtisw.fantasyNotes.model.DTOs.EntryDto;
import com.curtisw.fantasyNotes.model.DTOs.SectionDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class EntryInfoDto {

    private EntryDto entry;

    private List<SectionDto> entrySections;

    private List<EntryLinkSectionInfoDto> entryLinkSections;

}
