package com.curtisw.fantasyNotes.model.Entities;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name="entry_type")
public class EntryTypeEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long typeId;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private UserEntity user;

    private String name;

    private String typeDesc;

    private Boolean isDeleted;

    @OneToMany(mappedBy = "entryType", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<TypeSectionEntity> typeSections;
}
