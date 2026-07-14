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
@Table(name="section_links")
public class SectionLinkEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long sectionLinkId;

    @ManyToOne
    @JoinColumn(name = "section_id")
    private LinkSectionEntity linkSection;

    @ManyToOne
    @JoinColumn(name = "entry_id")
    private EntryEntity entry;


}
