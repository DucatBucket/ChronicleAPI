package com.curtisw.fantasyNotes.controller;

import com.curtisw.fantasyNotes.mapper.Mapper;
import com.curtisw.fantasyNotes.mapper.impl.UserMapper;
import com.curtisw.fantasyNotes.model.DTOs.EntryDto;
import com.curtisw.fantasyNotes.model.DTOs.UserDto;
import com.curtisw.fantasyNotes.model.Entities.UserEntity;
import com.curtisw.fantasyNotes.service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RequestMapping("/user")
@AllArgsConstructor(onConstructor = @__(@Autowired))
@RestController
public class UserController {

    private UserService userService;

    private Mapper<UserEntity,UserDto> userMapper;

    @PutMapping
    public ResponseEntity<UserDto> createUser(@RequestBody UserDto userDto) {
        UserEntity userEntity = this.userMapper.mapFrom(userDto);
        UserDto createdUser = this.userMapper.mapTo(this.userService.createUser(userEntity));

        return new ResponseEntity<>(createdUser, HttpStatus.CREATED);
    }
}
