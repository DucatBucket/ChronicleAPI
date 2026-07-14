package com.curtisw.fantasyNotes.repository;

import com.curtisw.fantasyNotes.model.Entities.SectionEntity;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SectionRepository extends CrudRepository<SectionEntity, Long> {

}
