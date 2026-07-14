package com.curtisw.fantasyNotes.model.Entities;


import com.curtisw.fantasyNotes.model.enums.SectionDataType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name="entry_section")
public class SectionEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long entrySectionId;

    @ManyToOne
    @JoinColumn(name = "entry_id")
    private EntryEntity entry;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "type_section_id")
    private TypeSectionEntity typeSection;

    private String sectionDesc;

    @Enumerated(EnumType.STRING)
    private SectionDataType sectionDataType;

    private String textValue;

    private Integer intValue;

    private Float floatValue;

    private Date dateValue;

    private Boolean isDeleted;
}
