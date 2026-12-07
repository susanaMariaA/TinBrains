package com.tinbrains.backend.repositories;

import java.util.List;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;

import com.tinbrains.backend.models.Author;

@Repository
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
	public List<Author> getAll() {
		return new ArrayList<>(ahm.values());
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
