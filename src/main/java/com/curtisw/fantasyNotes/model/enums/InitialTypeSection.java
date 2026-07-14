package com.curtisw.fantasyNotes.model.enums;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public enum InitialTypeSection {
    DESCRIPTION("Description", SectionDataType.TEXT),
    KNOWN("Known Characters", SectionDataType.LINK);

    public final String sectionDesc;
    public final SectionDataType sectionType;
}