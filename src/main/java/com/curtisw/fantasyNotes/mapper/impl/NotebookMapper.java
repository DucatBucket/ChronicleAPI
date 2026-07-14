package com.curtisw.fantasyNotes.mapper.impl;

import com.curtisw.fantasyNotes.mapper.Mapper;
import com.curtisw.fantasyNotes.model.DTOs.NotebookDto;
import com.curtisw.fantasyNotes.model.Entities.NoteBookEntity;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@AllArgsConstructor
@NoArgsConstructor
@Component
public class NotebookMapper implements Mapper<NoteBookEntity, NotebookDto> {
    private ModelMapper modelMapper;

    @Override
    public NotebookDto mapTo(NoteBookEntity notebookEntity) {
        return modelMapper.map(notebookEntity, NotebookDto.class);
    }

    @Override
    public NoteBookEntity mapFrom(NotebookDto notebookDto) {
        return modelMapper.map(notebookDto, NoteBookEntity.class);
    }
}
