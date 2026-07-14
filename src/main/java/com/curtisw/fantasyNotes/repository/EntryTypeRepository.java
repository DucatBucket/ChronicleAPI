package com.curtisw.fantasyNotes.repository;

import com.curtisw.fantasyNotes.model.Entities.EntryTypeEntity;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EntryTypeRepository extends CrudRepository<EntryTypeEntity, Long> {

}
