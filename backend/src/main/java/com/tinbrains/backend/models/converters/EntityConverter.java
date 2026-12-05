package com.tinbrains.backend.models.converters;

import com.tinbrains.backend.models._Entity;
import com.tinbrains.backend.models.DTOs.EntityDTO;

public abstract class EntityConverter<E extends _Entity, D extends EntityDTO>{
protected EntityConverter() {
		super();
	}
	
	public abstract E toEntity(D dto);
	
	public abstract D toDTO(E entity);
	
	public abstract Iterable<E> toEntity(Iterable<D> dtos);
	
	public abstract Iterable<D> toDTO(Iterable<E> entities);
}
