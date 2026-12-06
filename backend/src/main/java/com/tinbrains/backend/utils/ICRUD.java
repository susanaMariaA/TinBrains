package com.tinbrains.backend.utils;

import java.util.List;

import com.tinbrains.backend.models._Entity;

public interface ICRUD<E extends _Entity> {

	E create(E e);

	E read(Long id);

	List<E> getAll();

	E update(E e);

	void delete(long id);

}
