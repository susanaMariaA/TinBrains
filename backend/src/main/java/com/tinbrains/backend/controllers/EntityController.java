package com.tinbrains.backend.controllers;

import com.tinbrains.backend.models._Entity;
import com.tinbrains.backend.models.DTOs.EntityDTO;
import com.tinbrains.backend.models.converters.EntityConverter;
import com.tinbrains.backend.repositories.EntityRepository;
import com.tinbrains.backend.services.EntityService;
import com.tinbrains.backend.utils.ICRUDController;

public abstract class EntityController<S extends EntityService<R, E>, R extends EntityRepository<E>, C extends EntityConverter<E, D>, E extends _Entity, D extends EntityDTO>
		implements ICRUDController<D> {

	protected S service;
	protected C converter;

	public EntityController(S service, C converter) {
		this.service = service;
		this.converter = converter;
	}
}
