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

import com.tinbrains.backend.models._Subject;
import com.tinbrains.backend.models.DTOs.SubjectDTO;
import com.tinbrains.backend.models.converters.SubjectConverter;

import com.tinbrains.backend.services.SubjectService;


@RestController
@RequestMapping("/api/subjects")
public class SubjectController {
	private final SubjectService ss;
	private final SubjectConverter converter;

	public SubjectController(SubjectService ss, SubjectConverter converter) {
		this.ss = ss;
		this.converter = converter;
	}

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public SubjectDTO create(@RequestBody SubjectDTO dto) {
		_Subject saved = ss.create(converter.toEntity(dto));
		return converter.toDTO(saved);
	}

	@GetMapping
	public List<SubjectDTO> getAll() {
		return ss.getAll().stream().map(converter::toDTO).toList();
	}

	@GetMapping("/{id}")
	public SubjectDTO read(@PathVariable long id) {
		return converter.toDTO(ss.read(id));
	}

	@PutMapping("/{id}")
	public SubjectDTO update(@PathVariable Long id, @RequestBody SubjectDTO dto) {
		_Subject updated = ss.update(converter.toEntity(dto), id);
		return converter.toDTO(updated);
	}

	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void delete(@PathVariable long id) {
		ss.delete(id);
	}
}
