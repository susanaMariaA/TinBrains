package com.tinbrains.backend.services;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tinbrains.backend.models.Author;
import com.tinbrains.backend.repositories.AuthorRepository;

@Service
public class AuthorService extends EntityService<AuthorRepository, Author> {
	@Autowired
	AuthorRepository ar;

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
