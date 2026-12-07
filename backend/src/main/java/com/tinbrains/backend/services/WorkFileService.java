package com.tinbrains.backend.services;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tinbrains.backend.models.WorkFile;
import com.tinbrains.backend.repositories.WorkFileRepository;

@Service
public class WorkFileService extends EntityService<WorkFileRepository, WorkFile> {
	@Autowired
	WorkFileRepository repository;

	@Override
	public WorkFile create(WorkFile e) {
		return repository.create(e);
	}

	@Override
	public WorkFile read(Long id) {
	return repository.read(id);
	}

	@Override
	public List<WorkFile> getAll() {
		return repository.getAll();
	}

	@Override
	public WorkFile update(WorkFile e) {
		return repository.update(e);
	}

	@Override
	public void delete(long id) {
		repository.delete(id);
	}
	
}
