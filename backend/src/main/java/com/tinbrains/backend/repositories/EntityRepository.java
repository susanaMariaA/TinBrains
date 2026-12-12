package com.tinbrains.backend.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.NoRepositoryBean;

import com.tinbrains.backend.models._Entity;

@NoRepositoryBean
public interface EntityRepository<E extends _Entity> extends JpaRepository<E, Long> {
}
