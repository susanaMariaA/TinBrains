package com.tinbrains.backend.controllers;

import java.util.List;

import com.tinbrains.backend.models.Author;
import com.tinbrains.backend.models.DTOs.AuthorDTO;
import com.tinbrains.backend.models.converters.AuthorConverter;
import com.tinbrains.backend.repositories.AuthorRepository;
import com.tinbrains.backend.services.AuthorService;

public class AuthorController extends EntityController<AuthorService, AuthorRepository, AuthorConverter, Author, AuthorDTO> {
	AuthorService as = new AuthorService();

	public AuthorController(AuthorService service, AuthorConverter converter) {
		super(service, converter);
	}

	@Override
	public AuthorDTO create(AuthorDTO entity) {
		as.create(converter.toEntity(entity));
		return entity;
	}

	@Override
	public List<AuthorDTO> getAll() {
		List<Author> authors = as.getAll();
		return converter.toDTO(authors);
	}

	@Override
	public AuthorDTO read(long id) {
		Author author = as.read(id);
		return converter.toDTO(author);
	}

	@Override
	public AuthorDTO update(AuthorDTO entity) {
		as.update(converter.toEntity(entity));
		return entity;
	}

	@Override
	public void delete(long id) {
		as.delete(id);
	}

}
