package com.tinbrains.backend.services;

import java.util.List;

import com.tinbrains.backend.models.Author;
import com.tinbrains.backend.repositories.AuthorRepository;

public class AuthorService extends EntityService<AuthorRepository, Author> {
	AuthorRepository ar = new AuthorRepository();

	@Override
	public Author create(Author e) {
		return ar.create(e);
	}

	@Override
	public Author read(Long id) {
		return ar.read(id);
	}

	@Override
	public List<Author> getAll() {
		return ar.getAll();
	}

	@Override
	public Author update(Author e) {
		return ar.update(e);
	}

	@Override
	public void delete(long id) {
		ar.delete(id);
	}

}
