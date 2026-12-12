package com.tinbrains.backend.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.tinbrains.backend.models.Work;
import com.tinbrains.backend.repositories.WorkRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class WorkService {
	private final WorkRepository repository;

	public WorkService(WorkRepository repository) {
		this.repository = repository;
	}

	public Work create(Work work) {
		return repository.save(work);
	}
	
	public Work read(Long id) {
		return repository.findById(id)
				.orElseThrow(() -> new EntityNotFoundException("Work not found: " + id));
	}
	
	public List<Work> getAll(){
		return repository.findAll();
	}
	
	public Work update(Work work,Long id) {
		read(id);
		work.setId(id);
		return repository.save(work);
	}
	
	public void delete(Long id) {
		repository.deleteById(id);
	}
}
