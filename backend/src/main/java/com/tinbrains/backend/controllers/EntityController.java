package com.tinbrains.backend.controllers;

import com.tinbrains.backend.models._Entity;
import com.tinbrains.backend.models.DTOs.EntityDTO;
import com.tinbrains.backend.models.converters.EntityConverter;
import com.tinbrains.backend.services.EntityService;
import com.tinbrains.backend.utils.ICRUDController;

public abstract class EntityController<
S extends EntityService<E>,
C extends EntityConverter<E, D>,
E extends _Entity,
D extends EntityDTO>
implements ICRUDController<D> {

protected final S service;
protected final C converter;

protected EntityController(S service, C converter) {
this.service = service;
this.converter = converter;
}
}
