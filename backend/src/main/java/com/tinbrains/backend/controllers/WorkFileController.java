package com.tinbrains.backend.controllers;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import com.tinbrains.backend.models.WorkFile;
import com.tinbrains.backend.models.DTOs.WorkFileDTO;
import com.tinbrains.backend.models.converters.WorkFileConverter;
import com.tinbrains.backend.repositories.WorkFileRepository;
import com.tinbrains.backend.services.WorkFileService;

@RestController
public class WorkFileController
		extends EntityController<WorkFileService, WorkFileRepository, WorkFileConverter, WorkFile, WorkFileDTO> {
	@Autowired
	WorkFileService wfs;
	
	public WorkFileController(WorkFileService service, WorkFileConverter converter) {
		super(service, converter);
	}

	@Override
	public WorkFileDTO create(WorkFileDTO entity) {
		wfs.create(converter.toEntity(entity));
		return entity;
	}

	@Override
	public List<WorkFileDTO> getAll() {
		List<WorkFile> workFiles = wfs.getAll();
		return converter.toDTO(workFiles);
	}

	@Override
	public WorkFileDTO read(long id) {
		WorkFile workFile = wfs.read(id);
		return converter.toDTO(workFile);
	}

	@Override
	public WorkFileDTO update(WorkFileDTO entity) {
		wfs.update(converter.toEntity(entity));
		return entity;
	}

	@Override
	public void delete(long id) {
		wfs.delete(id);
	}
}
