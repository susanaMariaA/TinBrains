package com.tinbrains.backend.utils;

import java.util.List;

import com.tinbrains.backend.models.DTOs.EntityDTO;


public interface ICRUDController<D extends EntityDTO> {

	public D create(D entity);

	public List<D> getAll();

	public D read(long id);

	public D update(D entityDTO, Long id);

	public void delete(long id);
}
