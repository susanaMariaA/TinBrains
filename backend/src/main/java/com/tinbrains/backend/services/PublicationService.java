package com.tinbrains.backend.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.tinbrains.backend.models.Publication;
import com.tinbrains.backend.repositories.PublicationRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class PublicationService {
	private final PublicationRepository repository;

	public PublicationService(PublicationRepository repository) {
		this.repository = repository;
	}

	public Publication create(Publication publication) {
		return repository.save(publication);
	}

	public Publication read(Long id) {
		return repository.findById(id).orElseThrow(() -> new EntityNotFoundException("Publication not found: " + id));
	}

	public List<Publication> getAll() {
		return repository.findAll();
	}

	public Publication update(Publication publication, Long id) {
		read(id);
		publication.setId(id);
		return repository.save(publication);
	}

	public void delete(Long id) {
		repository.deleteById(id);
	}
}
