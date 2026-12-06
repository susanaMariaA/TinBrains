package com.tinbrains.backend.repositories;

import java.util.HashMap;

import com.tinbrains.backend.models.WorkReference;

public class WorkReferenceRepository extends EntityRepository<WorkReference> {
	HashMap<Long, WorkReference> workRefs = new HashMap<>();

	@Override
	public WorkReference create(WorkReference e) {
		return workRefs.put(e.getId(), e);
	}

	@Override
	public WorkReference read(Long id) {
		return workRefs.get(id);
	}

	@Override
	public Iterable<WorkReference> getAll() {
		return workRefs.values();
	}

	@Override
	public WorkReference update(WorkReference e) {
		return workRefs.put(e.getId(), e);
	}

	@Override
	public void delete(long id) {
		workRefs.remove(id);
	}
}
