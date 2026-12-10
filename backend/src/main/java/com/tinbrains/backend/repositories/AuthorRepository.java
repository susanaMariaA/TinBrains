package com.tinbrains.backend.repositories;

import org.springframework.stereotype.Repository;

import com.tinbrains.backend.models.Author;

@Repository
public interface AuthorRepository extends EntityRepository<Author> {

}
