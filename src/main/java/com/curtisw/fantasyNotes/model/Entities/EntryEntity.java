package com.curtisw.fantasyNotes.model.Entities;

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
@Table(name="entry")
public class EntryEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long entryId;

    @ManyToOne
    @JoinColumn(name = "notebook_id")
    private NoteBookEntity notebook;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "type_id")
    private EntryTypeEntity entryType;

    private String name;

    private Date created;

    private Date updated;

    private Boolean isDeleted;

}
