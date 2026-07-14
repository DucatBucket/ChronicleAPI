package com.curtisw.fantasyNotes.model.enums;

import lombok.AllArgsConstructor;

import java.util.List;

import static com.curtisw.fantasyNotes.model.enums.InitialTypeSection.DESCRIPTION;
import static com.curtisw.fantasyNotes.model.enums.InitialTypeSection.KNOWN;

@AllArgsConstructor
public enum InitialEntryType {
    CHARACTER("Character", "A Character", List.of(DESCRIPTION, KNOWN)),
    PLACE("Place", "A Place", List.of(DESCRIPTION)),
    EVENT("Event", "An event which occurred", List.of(DESCRIPTION));

    public final String name;
    public final String typeDesc;
    public final List<InitialTypeSection> typeSections;
}
