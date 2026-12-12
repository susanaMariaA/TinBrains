package com.tinbrains.backend.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.tinbrains.backend.models.WorkReference;
import com.tinbrains.backend.repositories.WorkReferenceRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class WorkReferenceService{
	private final WorkReferenceRepository repository;

	public WorkReferenceService(WorkReferenceRepository repository) {
		this.repository = repository;
	}

	public WorkReference create(WorkReference workReference) {
		return repository.save(workReference);
	}

	public WorkReference read(Long id) {
		return repository.findById(id).orElseThrow(() -> new EntityNotFoundException("Reference not found: " + id));
	}

	public List<WorkReference> getAll() {
		return repository.findAll();
	}

	public WorkReference update(WorkReference workReference, Long id) {
		read(id);
		workReference.setId(id);
		return repository.save(workReference);
	}

	public void delete(Long id) {
		repository.deleteById(id);
	}
}
