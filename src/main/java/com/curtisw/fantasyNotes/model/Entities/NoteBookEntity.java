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
@Table(name="notebook")
public class NoteBookEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long notebookId;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private UserEntity user;

    private String name;

    private String colorCode;

    private Boolean isPublic;

    private Boolean isDeleted;

}
