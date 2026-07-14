package com.curtisw.fantasyNotes.model.DTOs;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class NotebookDto {

    private Long notebookId;

    private UserDto userId;

    private String name;

    private String colorCode;

    private Boolean isPublic;

    private Boolean isDeleted;

}
