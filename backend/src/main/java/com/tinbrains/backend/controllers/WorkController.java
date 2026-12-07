package com.tinbrains.backend.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tinbrains.backend.models.Work;
import com.tinbrains.backend.models.DTOs.WorkDTO;
import com.tinbrains.backend.models.converters.WorkConverter;
import com.tinbrains.backend.repositories.WorkRepository;
import com.tinbrains.backend.services.WorkService;

@RestController
@RequestMapping("/api/work")
public class WorkController extends EntityController<WorkService, WorkRepository, WorkConverter, Work, WorkDTO> {

	@Autowired
	private WorkService ws;

	public WorkController(WorkService service, WorkConverter converter) {
		super(service, converter);
	}

	@Override
	public WorkDTO create(WorkDTO entity) {
		ws.create(converter.toEntity(entity));
		return entity;
	}

	@Override
	public List<WorkDTO> getAll() {
		List<Work> works = ws.getAll();
		return converter.toDTO(works);
	}

	@Override
	public WorkDTO read(long id) {
		Work work = ws.read(id);
		return converter.toDTO(work);
	}

	@Override
	public WorkDTO update(WorkDTO entity) {
		ws.update(converter.toEntity(entity));
		return entity;
	}

	@Override
	public void delete(long id) {
		ws.delete(id);
	}
}
