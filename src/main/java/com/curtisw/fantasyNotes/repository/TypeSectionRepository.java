package com.curtisw.fantasyNotes.repository;

import com.curtisw.fantasyNotes.model.Entities.TypeSectionEntity;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TypeSectionRepository extends CrudRepository<TypeSectionEntity, Long> {

}
