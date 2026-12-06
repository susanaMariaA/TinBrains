package com.tinbrains.backend.services;

import com.tinbrains.backend.models.WorkReference;
import com.tinbrains.backend.repositories.WorkReferenceRepository;

public class WorkReferenceService extends EntityService<WorkReferenceRepository, WorkReference> {
	WorkReferenceRepository repository = new WorkReferenceRepository();

	@Override
	public WorkReference create(WorkReference e) {
		return repository.create(e);
	}

	@Override
	public WorkReference read(Long id) {
		return repository.read(id);
	}

	@Override
	public Iterable<WorkReference> getAll() {
		return repository.getAll();
	}

	@Override
	public WorkReference update(WorkReference e) {
		return repository.update(e);
	}

	@Override
	public void delete(long id) {
	repository.delete(id);
	}
}
