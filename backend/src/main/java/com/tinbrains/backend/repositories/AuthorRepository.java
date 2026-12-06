package com.tinbrains.backend.repositories;

import java.util.HashMap;

import com.tinbrains.backend.models.Author;

public class AuthorRepository extends EntityRepository<Author> {
	HashMap<Long, Author> ahm = new HashMap<>();

	@Override
	public Author create(Author e) {
		return ahm.put(e.getId(), e);
	}

	@Override
	public Author read(Long id) {
		return ahm.get(id);
	}

	@Override
	public Iterable<Author> getAll() {
		return ahm.values();
	}

	@Override
	public Author update(Author e) {
		return ahm.put(e.getId(), e);
	}

	@Override
	public void delete(long id) {
	ahm.remove(id);
	}

}
