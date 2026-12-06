package com.tinbrains.backend.services;

import com.tinbrains.backend.models.WorkFile;
import com.tinbrains.backend.repositories.WorkFileRepository;

public class WorkFileService extends EntityService<WorkFileRepository, WorkFile> {
	WorkFileRepository repository = new WorkFileRepository();

	@Override
	public WorkFile create(WorkFile e) {
		return repository.create(e);
	}

	@Override
	public WorkFile read(Long id) {
	return repository.read(id);
	}

	@Override
	public Iterable<WorkFile> getAll() {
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
