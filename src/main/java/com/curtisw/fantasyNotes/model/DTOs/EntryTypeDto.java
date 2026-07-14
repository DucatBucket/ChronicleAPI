package com.curtisw.fantasyNotes.model.DTOs;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class EntryTypeDto {

    private Long typeId;

    private UserDto user;

    private String name;

    private String typeDesc;

    private Boolean isDeleted;

}
