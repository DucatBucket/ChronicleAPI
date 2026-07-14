package com.curtisw.fantasyNotes.mapper.impl;

import com.curtisw.fantasyNotes.model.DTOs.CompositeDTOs.EntryInfoDto;
import com.curtisw.fantasyNotes.model.DTOs.EntryDto;
import com.curtisw.fantasyNotes.model.Entities.EntryEntity;
import com.curtisw.fantasyNotes.model.Entities.LinkSectionEntity;
import com.curtisw.fantasyNotes.model.Entities.SectionEntity;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Component
public class EntryInfoMapper {
    private ModelMapper modelMapper;

    private EntryMapper entryMapper;

    public EntryInfoDto mapTo(EntryEntity entryEntity, List<SectionEntity> sectionEntities, List<LinkSectionEntity> linkSectionEntities) {
        EntryDto entryDto = entryMapper.mapTo(entryEntity);
        return null;

    }
}
