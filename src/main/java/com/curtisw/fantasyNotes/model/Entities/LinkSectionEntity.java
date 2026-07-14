package com.curtisw.fantasyNotes.model.Entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name="entry_Link_section")
public class LinkSectionEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long entrySectionId;

    @ManyToOne
    @JoinColumn(name = "entry_id")
    private EntryEntity entry;

    @ManyToOne
    @JoinColumn(name = "type_section_id")
    private TypeSectionEntity typeSection;

    @ManyToOne
    @JoinColumn(name = "type_id")
    private EntryTypeEntity entryType;

    private String name;

    private int position;

    private Boolean isDeleted;
}
