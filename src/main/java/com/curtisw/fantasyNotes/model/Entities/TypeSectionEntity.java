package com.curtisw.fantasyNotes.model.Entities;


import com.curtisw.fantasyNotes.model.enums.SectionDataType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name="type_section")
public class TypeSectionEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long typeSectionId;

    @ManyToOne
    @JoinColumn(name = "entry_type_id")
    private EntryTypeEntity entryType;

    private String sectionDesc;

    private SectionDataType sectionType;

    private Boolean isDeleted;

}
