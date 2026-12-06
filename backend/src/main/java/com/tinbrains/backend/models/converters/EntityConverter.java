package com.tinbrains.backend.models.converters;

import java.util.List;

import com.tinbrains.backend.models._Entity;
import com.tinbrains.backend.models.DTOs.EntityDTO;

public abstract class EntityConverter<E extends _Entity, D extends EntityDTO>{
protected EntityConverter() {
		super();
	}
	
	public abstract E toEntity(D dto);
	
	public abstract D toDTO(E entity);
	
	public abstract List<E> toEntity(List<D> dtos);
	
	public abstract List<D> toDTO(List<E> entities);
}
