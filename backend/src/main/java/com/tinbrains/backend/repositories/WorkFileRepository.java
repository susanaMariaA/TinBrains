package com.tinbrains.backend.repositories;

import java.util.HashMap;

import com.tinbrains.backend.models.WorkFile;

public class WorkFileRepository extends EntityRepository<WorkFile> {
	HashMap<Long, WorkFile> workFiles = new HashMap<Long, WorkFile>();

	@Override
	public WorkFile create(WorkFile e) {
		return workFiles.put(e.getId(), e);
	}

	@Override
	public WorkFile read(Long id) {
		return workFiles.get(id);
	}

	@Override
	public Iterable<WorkFile> getAll() {
		return workFiles.values();
	}

	@Override
	public WorkFile update(WorkFile e) {
		return workFiles.put(e.getId(), e);
	}

	@Override
	public void delete(long id) {
		workFiles.remove(id);
	}
}
