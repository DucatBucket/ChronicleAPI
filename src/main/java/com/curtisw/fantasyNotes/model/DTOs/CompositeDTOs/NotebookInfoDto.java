package com.curtisw.fantasyNotes.model.DTOs.CompositeDTOs;

import com.curtisw.fantasyNotes.model.DTOs.EntryDto;
import com.curtisw.fantasyNotes.model.DTOs.NotebookDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class NotebookInfoDto {
    NotebookDto notebook;

    Map<String, List<EntryDto>> entries;
}
