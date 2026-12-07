package com.tinbrains.backend.repositories;

import java.util.List;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;

import com.tinbrains.backend.models._Subject;

@Repository
public class SubjectRepository extends EntityRepository<_Subject>{
	HashMap<Long, _Subject> subjects = new HashMap<>();

	@Override
	public _Subject create(_Subject e) {
		return subjects.put(e.getId(), e);
	}

	@Override
	public _Subject read(Long id) {
		return subjects.get(id);
	}

	@Override
	public List<_Subject> getAll() {
		return new ArrayList<>(subjects.values());
	}

	@Override
	public _Subject update(_Subject e) {
		return subjects.put(e.getId(), e);
	}

	@Override
	public void delete(long id) {
		subjects.remove(id);
	}

	
 
}
