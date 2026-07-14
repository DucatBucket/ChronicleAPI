package com.curtisw.fantasyNotes.mapper.impl;

import com.curtisw.fantasyNotes.mapper.Mapper;
import com.curtisw.fantasyNotes.model.DTOs.UserDto;
import com.curtisw.fantasyNotes.model.Entities.UserEntity;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@AllArgsConstructor(onConstructor = @__(@Autowired))
@Component
public class UserMapper implements Mapper<UserEntity, UserDto> {
    private ModelMapper modelMapper;

    @Override
    public UserDto mapTo(UserEntity userEntity) {
        return modelMapper.map(userEntity, UserDto.class);
    }

    @Override
    public UserEntity mapFrom(UserDto userDto) {
        return modelMapper.map(userDto, UserEntity.class);
    }
}
