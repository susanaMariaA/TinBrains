package com.tinbrains.backend.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.tinbrains.backend.models.WorkFile;
import com.tinbrains.backend.repositories.WorkFileRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class WorkFileService{
	private final WorkFileRepository repository;

	public WorkFileService(WorkFileRepository repository) {
		this.repository = repository;
	}

	public WorkFile create(WorkFile workFile) {
		return repository.save(workFile);
	}

	public WorkFile read(Long id) {
		return repository.findById(id).orElseThrow(() -> new EntityNotFoundException("File not found: " + id));
	}

	public List<WorkFile> getAll() {
		return repository.findAll();
	}

	public WorkFile update(WorkFile workFile, Long id) {
		read(id);
		workFile.setId(id);
		return repository.save(workFile);
	}

	public void delete(Long id) {
		repository.deleteById(id);
	}
}
