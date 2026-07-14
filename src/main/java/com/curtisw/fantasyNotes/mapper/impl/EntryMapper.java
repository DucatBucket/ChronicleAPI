package com.curtisw.fantasyNotes.mapper.impl;

import com.curtisw.fantasyNotes.mapper.Mapper;
import com.curtisw.fantasyNotes.model.DTOs.EntryDto;
import com.curtisw.fantasyNotes.model.Entities.EntryEntity;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@AllArgsConstructor
@NoArgsConstructor
@Component
public class EntryMapper implements Mapper<EntryEntity, EntryDto> {
    private ModelMapper modelMapper;

    @Override
    public EntryDto mapTo(EntryEntity entryEntity) {
        return modelMapper.map(entryEntity, EntryDto.class);
    }

    @Override
    public EntryEntity mapFrom(EntryDto entryDto) {
        return modelMapper.map(entryDto, EntryEntity.class);
    }
}
