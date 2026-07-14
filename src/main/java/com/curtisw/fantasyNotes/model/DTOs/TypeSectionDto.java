package com.curtisw.fantasyNotes.model.DTOs;

import com.curtisw.fantasyNotes.model.enums.SectionDataType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TypeSectionDto {

    private Long typeSectionId;

    private EntryTypeDto entryType;

    private String sectionDesc;

    private SectionDataType sectionType;

    private Boolean isDeleted;

}
