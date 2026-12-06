package com.tinbrains.backend.services;

import java.util.List;

import com.tinbrains.backend.models.Publication;
import com.tinbrains.backend.repositories.PublicationRepository;

public class PublicationService extends EntityService<PublicationRepository, Publication> {
	PublicationRepository repository = new PublicationRepository();
	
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
