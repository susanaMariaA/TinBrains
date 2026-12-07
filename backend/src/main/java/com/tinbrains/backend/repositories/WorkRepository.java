package com.tinbrains.backend.repositories;

import java.util.List;

import java.util.ArrayList;
import java.util.HashMap;
import org.springframework.stereotype.Repository;

import com.tinbrains.backend.models.Work;

@Repository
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
	public List<Work> getAll() {
		return new ArrayList<>(whm.values());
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
