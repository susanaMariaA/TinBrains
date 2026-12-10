package com.tinbrains.backend.services;

import com.tinbrains.backend.models._Entity;
import com.tinbrains.backend.repositories.EntityRepository;

public abstract class EntityService<E extends _Entity> {
	private final EntityRepository<E> repository;
	
	public EntityService(EntityRepository<E> repository){
		this.repository=repository;
	}

	public EntityRepository<E> getRepository() {
		return repository;
	}

}
