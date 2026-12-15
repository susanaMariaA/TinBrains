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

import com.tinbrains.backend.models.WorkFile;
import com.tinbrains.backend.models.DTOs.WorkFileDTO;
import com.tinbrains.backend.models.converters.WorkFileConverter;
import com.tinbrains.backend.services.WorkFileService;

@RestController
@RequestMapping("/api/files")
public class WorkFileController{

	private final WorkFileService wfs;
	private final WorkFileConverter converter;

	public WorkFileController(WorkFileService wfs, WorkFileConverter converter) {
		this.wfs = wfs;
		this.converter = converter;
	}

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public WorkFileDTO create(@RequestBody WorkFileDTO dto) {
		WorkFile saved = wfs.create(converter.toEntity(dto));
		return converter.toDTO(saved);
	}

	@GetMapping
	public List<WorkFileDTO> getAll() {
		return wfs.getAll().stream().map(converter::toDTO).toList();
	}

	@GetMapping("/{id}")
	public WorkFileDTO read(@PathVariable long id) {
		return converter.toDTO(wfs.read(id));
	}

	@PutMapping("/{id}")
	public WorkFileDTO update(@PathVariable Long id, @RequestBody WorkFileDTO dto) {
		WorkFile updated = wfs.update(converter.toEntity(dto), id);
		return converter.toDTO(updated);
	}

	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void delete(@PathVariable long id) {
		wfs.delete(id);
	}
}
