package com.tinbrains.backend.controllers;

import com.tinbrains.backend.models.Work;
import com.tinbrains.backend.models.DTOs.WorkDTO;
import com.tinbrains.backend.models.converters.WorkConverter;
import com.tinbrains.backend.repositories.WorkRepository;
import com.tinbrains.backend.services.WorkService;

public class WorkController extends EntityController<WorkService, WorkRepository, WorkConverter, Work, WorkDTO> {

	public WorkController(WorkService service, WorkConverter converter) {
		super(service, converter);
	}

	@Override
	public WorkDTO create(WorkDTO entity) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Iterable<WorkDTO> getAll() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public WorkDTO read(long id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public WorkDTO update(WorkDTO entity) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void delete(long id) {
		// TODO Auto-generated method stub
		
	}

}
