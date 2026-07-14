package com.curtisw.fantasyNotes.repository;

import com.curtisw.fantasyNotes.model.Entities.SectionLinkEntity;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SectionLinkRepository extends CrudRepository<SectionLinkEntity, Long> {

}
