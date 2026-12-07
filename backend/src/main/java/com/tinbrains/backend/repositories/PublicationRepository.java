package com.tinbrains.backend.repositories;

import java.util.List;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;

import com.tinbrains.backend.models.Publication;

@Repository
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
	public List<Publication> getAll() {
		return new ArrayList<>(phm.values());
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
