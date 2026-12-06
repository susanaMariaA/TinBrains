package com.tinbrains.backend.repositories;

import java.util.HashMap;

import com.tinbrains.backend.models.Publication;

public class PublicationRepository extends EntityRepository<Publication> {
	HashMap<Long, Publication> phm = new HashMap<Long, Publication>();

	@Override
	public Publication create(Publication e) {
		return phm.put(e.getId(), e);
	}

	@Override
	public Publication read(Long id) {
		return phm.get(id);
	}

	@Override
	public Iterable<Publication> getAll() {
		return phm.values();
	}

	@Override
	public Publication update(Publication e) {
		return phm.put(e.getId(), e);
	}

	@Override
	public void delete(long id) {
		phm.remove(id);
	}

}
