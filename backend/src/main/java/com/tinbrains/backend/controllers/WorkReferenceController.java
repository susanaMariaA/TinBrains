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

import com.tinbrains.backend.models.WorkReference;
import com.tinbrains.backend.models.DTOs.WorkReferenceDTO;
import com.tinbrains.backend.models.converters.WorkReferenceConverter;
import com.tinbrains.backend.services.WorkReferenceService;

@RestController
@RequestMapping("/api/references")
public class WorkReferenceController{

	private final WorkReferenceService wrs;
	private final WorkReferenceConverter converter;

	public WorkReferenceController(WorkReferenceService wrs, WorkReferenceConverter converter) {
		this.wrs = wrs;
		this.converter = converter;
	}

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public WorkReferenceDTO create(@RequestBody WorkReferenceDTO dto) {
		WorkReference saved = wrs.create(converter.toEntity(dto));
		return converter.toDTO(saved);
	}

	@GetMapping
	public List<WorkReferenceDTO> getAll() {
		return wrs.getAll().stream().map(converter::toDTO).toList();
	}

	@GetMapping("/{id}")
	public WorkReferenceDTO read(@PathVariable long id) {
		return converter.toDTO(wrs.read(id));
	}

	@PutMapping("/{id}")
	public WorkReferenceDTO update(@PathVariable Long id, @RequestBody WorkReferenceDTO dto) {
		WorkReference updated = wrs.update(converter.toEntity(dto), id);
		return converter.toDTO(updated);
	}

	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void delete(@PathVariable long id) {
		wrs.delete(id);
	}
}
