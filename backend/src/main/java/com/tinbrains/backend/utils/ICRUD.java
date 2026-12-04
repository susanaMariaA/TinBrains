package com.tinbrains.backend.utils;

import com.tinbrains.backend.models._Entity;

public interface ICRUD<E extends _Entity> {

	E create(E e);

	E read(Long id);

	Iterable<E> getAll();

	E update(E e);

	void delete(long id);

}
