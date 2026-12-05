package com.tinbrains.backend.repositories;

import java.util.HashMap;

import com.tinbrains.backend.models.Work;

public class WorkRepository extends EntityRepository<Work> {
	HashMap<Long, Work> whm = new HashMap<Long, Work>();

	@Override
	public Work create(Work e) {
		return whm.put(e.getId(), e);
	}

	@Override
	public Work read(Long id) {
		return whm.get(id);
	}

	@Override
	public Iterable<Work> getAll() {
		return whm.values();
	}

	@Override
	public Work update(Work e) {
		return whm.put(e.getId(), e);
	}

	@Override
	public void delete(long id) {
		whm.remove(id);
	}

}
