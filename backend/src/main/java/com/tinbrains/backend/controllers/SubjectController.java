package com.tinbrains.backend.controllers;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import com.tinbrains.backend.models._Subject;
import com.tinbrains.backend.models.DTOs.SubjectDTO;
import com.tinbrains.backend.models.converters.SubjectConverter;
import com.tinbrains.backend.repositories.SubjectRepository;
import com.tinbrains.backend.services.SubjectService;

@RestController
public class SubjectController
		extends EntityController<SubjectService, SubjectRepository, SubjectConverter, _Subject, SubjectDTO> {
	@Autowired
	SubjectService ss;

	public SubjectController(SubjectService service, SubjectConverter converter) {
		super(service, converter);
	}

	@Override
	public SubjectDTO create(SubjectDTO entity) {
		ss.create(converter.toEntity(entity));
		return entity;
	}

	@Override
	public List<SubjectDTO> getAll() {
		List<_Subject> subjects = ss.getAll();
		return converter.toDTO(subjects);
	}

	@Override
	public SubjectDTO read(long id) {
		_Subject subject = ss.read(id);
		return converter.toDTO(subject);
	}

	@Override
	public SubjectDTO update(SubjectDTO entity) {
		ss.update(converter.toEntity(entity));
		return entity;
	}

	@Override
	public void delete(long id) {
		ss.delete(id);
	}
}
