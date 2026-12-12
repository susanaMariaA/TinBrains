package com.tinbrains.backend.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.tinbrains.backend.models._Subject;
import com.tinbrains.backend.repositories.SubjectRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class SubjectService{
	private final SubjectRepository repository;

	public SubjectService(SubjectRepository repository) {
		this.repository = repository;
	}

	public _Subject create(_Subject subject) {
		return repository.save(subject);
	}

	public _Subject read(Long id) {
		return repository.findById(id).orElseThrow(() -> new EntityNotFoundException("Subject not found: " + id));
	}

	public List<_Subject> getAll() {
		return repository.findAll();
	}

	public _Subject update(_Subject Subject, Long id) {
		read(id);
		Subject.setId(id);
		return repository.save(Subject);
	}

	public void delete(Long id) {
		repository.deleteById(id);
	}
}
