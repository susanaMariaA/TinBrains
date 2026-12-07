package com.tinbrains.backend.services;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tinbrains.backend.models.Publication;
import com.tinbrains.backend.repositories.PublicationRepository;

@Service
public class PublicationService extends EntityService<PublicationRepository, Publication> {
	@Autowired
	PublicationRepository repository;
	
	@Override
	public Publication create(Publication e) {
		return repository.create(e);
	}

	@Override
	public Publication read(Long id) {
		return repository.read(id);
	}

	@Override
	public List<Publication> getAll() {
		return repository.getAll();
	}

	@Override
	public Publication update(Publication e) {
		return repository.update(e);
	}

	@Override
	public void delete(long id) {
		repository.delete(id);
	}

}
