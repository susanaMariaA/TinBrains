package com.tinbrains.backend.repositories;

import java.util.List;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;

import com.tinbrains.backend.models.WorkReference;

@Repository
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
	public List<WorkReference> getAll() {
		return new ArrayList<>(workRefs.values());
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
