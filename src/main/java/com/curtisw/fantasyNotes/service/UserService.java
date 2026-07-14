package com.curtisw.fantasyNotes.service;

import com.curtisw.fantasyNotes.model.DTOs.UserDto;
import com.curtisw.fantasyNotes.model.Entities.EntryTypeEntity;
import com.curtisw.fantasyNotes.model.Entities.TypeSectionEntity;
import com.curtisw.fantasyNotes.model.Entities.UserEntity;
import com.curtisw.fantasyNotes.model.enums.InitialEntryType;
import com.curtisw.fantasyNotes.repository.EntryTypeRepository;
import com.curtisw.fantasyNotes.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
@AllArgsConstructor(onConstructor = @__(@Autowired))
public class UserService {
    private UserRepository userRepository;

    private EntryTypeRepository entryTypeRepository; //TODO replace usages with calls to corresponding service when it's created

    public UserEntity createUser(UserEntity user) {
        UserEntity createdUser = this.userRepository.save(user);

        setupNewUserData(user);

        return user;
    }

    private void setupNewUserData(UserEntity user) {
        List<EntryTypeEntity> initialTypes = buildInitialEntryTypes(user);
        List<EntryTypeEntity> createdTypes = new ArrayList<>();

        this.entryTypeRepository.saveAll(initialTypes);
    }

    private List<EntryTypeEntity> buildInitialEntryTypes(UserEntity user) {
        return Arrays.stream(InitialEntryType.values())
                .map(type -> {
                    EntryTypeEntity entryType = EntryTypeEntity.builder()
                            .user(user)
                            .name(type.name)
                            .typeDesc(type.typeDesc)
                            .isDeleted(false)
                            .build();

                    List<TypeSectionEntity> typeSections = type.typeSections.stream()
                            .map(section -> TypeSectionEntity.builder()
                                    .entryType(entryType)
                                    .sectionDesc(section.sectionDesc)
                                    .sectionType(section.sectionType)
                                    .isDeleted(false)
                                    .build())
                            .toList();

                    entryType.setTypeSections(typeSections);
                    return entryType;
                })
                .toList();
    }
}
