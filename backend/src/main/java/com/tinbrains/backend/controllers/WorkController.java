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

import com.tinbrains.backend.models.Work;
import com.tinbrains.backend.models.DTOs.WorkDTO;
import com.tinbrains.backend.models.converters.WorkConverter;
import com.tinbrains.backend.services.WorkService;

@RestController
@RequestMapping("/api/work")
public class WorkController{

	private final WorkService ws;
	private final WorkConverter converter;

	public WorkController(WorkService ws, WorkConverter converter) {
		this.ws = ws;
		this.converter = converter;
	}

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public WorkDTO create(@RequestBody WorkDTO dto) {
		Work saved = ws.create(converter.toEntity(dto));
		return converter.toDTO(saved);
	}

	@GetMapping
	public List<WorkDTO> getAll() {
		return ws.getAll().stream().map(converter::toDTO).toList();
	}

	@GetMapping("/{id}")
	public WorkDTO read(@PathVariable long id) {
		return converter.toDTO(ws.read(id));
	}

	@PutMapping("/{id}")
	public WorkDTO update(@PathVariable Long id, @RequestBody WorkDTO dto) {
		Work updated = ws.update(converter.toEntity(dto), id);
		return converter.toDTO(updated);
	}

	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void delete(@PathVariable long id) {
		ws.delete(id);
	}
}
