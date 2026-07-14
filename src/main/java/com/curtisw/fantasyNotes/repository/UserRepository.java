package com.curtisw.fantasyNotes.repository;

import com.curtisw.fantasyNotes.model.Entities.UserEntity;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends CrudRepository<UserEntity, Long> {

}
