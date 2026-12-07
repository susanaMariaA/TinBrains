package com.tinbrains.backend.controllers;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import com.tinbrains.backend.models.WorkReference;
import com.tinbrains.backend.models.DTOs.WorkReferenceDTO;
import com.tinbrains.backend.models.converters.WorkReferenceConverter;
import com.tinbrains.backend.repositories.WorkReferenceRepository;
import com.tinbrains.backend.services.WorkReferenceService;

@RestController
public class WorkReferenceController extends
		EntityController<WorkReferenceService, WorkReferenceRepository, WorkReferenceConverter, WorkReference, WorkReferenceDTO> {
	@Autowired
	WorkReferenceService wrs;
	public WorkReferenceController(WorkReferenceService service, WorkReferenceConverter converter) {
		super(service, converter);
	}
	@Override
	public WorkReferenceDTO create(WorkReferenceDTO entity) {
		wrs.create(converter.toEntity(entity));
		return entity;
	}
	@Override
	public List<WorkReferenceDTO> getAll() {
		List<WorkReference> workRefs = wrs.getAll();
		return converter.toDTO(workRefs);
	}
	@Override
	public WorkReferenceDTO read(long id) {
		WorkReference workRef = wrs.read(id);
		return converter.toDTO(workRef);
	}
	@Override
	public WorkReferenceDTO update(WorkReferenceDTO entity) {
		wrs.update(converter.toEntity(entity));
		return entity;
	}
	@Override
	public void delete(long id) {
	wrs.delete(id);
	}	
}
