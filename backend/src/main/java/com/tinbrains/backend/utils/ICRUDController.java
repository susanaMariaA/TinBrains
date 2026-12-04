package com.tinbrains.backend.utils;

import com.tinbrains.backend.models.DTOs.EntityDTO;


public interface ICRUDController<D extends EntityDTO> {

	public D create(D entity);

	public Iterable<D> getAll();

	public D read(long id);

	public D update(D entity);

	public void delete(long id);
}
