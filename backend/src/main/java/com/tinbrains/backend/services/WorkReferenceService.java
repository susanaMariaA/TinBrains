package com.tinbrains.backend.services;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tinbrains.backend.models.WorkReference;
import com.tinbrains.backend.repositories.WorkReferenceRepository;

@Service
public class WorkReferenceService extends EntityService<WorkReferenceRepository, WorkReference> {
	@Autowired
	WorkReferenceRepository repository;

	@Override
	public WorkReference create(WorkReference e) {
		return repository.create(e);
	}

	@Override
	public WorkReference read(Long id) {
		return repository.read(id);
	}

	@Override
	public List<WorkReference> getAll() {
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
