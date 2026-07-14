package com.curtisw.fantasyNotes.model.DTOs;

import com.curtisw.fantasyNotes.model.enums.SectionDataType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SectionDto {

    private Long entrySectionId;

    private EntryDto entry;

    private TypeSectionDto typeSection;

    private String name;

    private int position;

    private SectionDataType sectionDataType;

    private String textValue;

    private Integer intValue;

    private Float floatValue;

    private Date dateValue;

    private Boolean isDeleted;

}
