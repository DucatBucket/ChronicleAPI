package com.curtisw.fantasyNotes.repository;

import com.curtisw.fantasyNotes.model.Entities.LinkSectionEntity;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LinkSectionRepository extends CrudRepository<LinkSectionEntity, Long> {

}
