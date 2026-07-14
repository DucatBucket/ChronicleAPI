package com.curtisw.fantasyNotes.model.DTOs;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class EntryDto {

    private Long entryId;

    private NotebookDto notebook;

    private EntryTypeDto entryType;

    private String name;

    private Date created;

    private Date updated;

    private Boolean isDeleted;

}
