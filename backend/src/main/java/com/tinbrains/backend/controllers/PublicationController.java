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

import com.tinbrains.backend.models.Publication;
import com.tinbrains.backend.models.DTOs.PublicationDTO;
import com.tinbrains.backend.models.converters.PublicationConverter;
import com.tinbrains.backend.services.PublicationService;


@RestController
@RequestMapping("/api/publications")
public class PublicationController{

	private final PublicationService ps;
	private final PublicationConverter converter;

	public PublicationController(PublicationService ps, PublicationConverter converter) {
		this.ps = ps;
		this.converter = converter;
	}

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public PublicationDTO create(@RequestBody PublicationDTO dto) {
		Publication saved = ps.create(converter.toEntity(dto));
		return converter.toDTO(saved);
	}

	@GetMapping
	public List<PublicationDTO> getAll() {
		return ps.getAll().stream().map(converter::toDTO).toList();
	}

	@GetMapping("/{id}")
	public PublicationDTO read(@PathVariable long id) {
		return converter.toDTO(ps.read(id));
	}

	@PutMapping("/{id}")
	public PublicationDTO update(@PathVariable Long id, @RequestBody PublicationDTO dto) {
		Publication updated = ps.update(converter.toEntity(dto), id);
		return converter.toDTO(updated);
	}

	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void delete(@PathVariable long id) {
		ps.delete(id);
	}
}
