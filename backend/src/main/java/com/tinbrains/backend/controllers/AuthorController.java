package com.tinbrains.backend.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.tinbrains.backend.models.Author;
import com.tinbrains.backend.models.DTOs.AuthorDTO;
import com.tinbrains.backend.models.converters.AuthorConverter;
import com.tinbrains.backend.services.AuthorService;

@RestController
@RequestMapping("/api/authors")
public class AuthorController {
	private final AuthorService as;
	private final AuthorConverter converter;

	public AuthorController(AuthorService as, AuthorConverter converter) {
		this.as = as;
		this.converter = converter;
	}

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public AuthorDTO create(@RequestBody AuthorDTO dto) {
		Author saved = as.create(converter.toEntity(dto));
		return converter.toDTO(saved);
	}

	@GetMapping
	public List<AuthorDTO> getAll() {
		return as.getAll().stream().map(converter::toDTO).toList();
	}

	@GetMapping("/{id}")
	public AuthorDTO read(@PathVariable long id) {
		return converter.toDTO(as.read(id));
	}

	@PutMapping("/{id}")
	public AuthorDTO update(@PathVariable Long id, @RequestBody AuthorDTO dto) {
		Author updated = as.update(converter.toEntity(dto), id);
		return converter.toDTO(updated);
	}

	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void delete(@PathVariable long id) {
		as.delete(id);
	}
}
