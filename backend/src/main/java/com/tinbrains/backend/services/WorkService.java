package com.tinbrains.backend.services;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tinbrains.backend.models.Work;
import com.tinbrains.backend.repositories.WorkRepository;

@Service
public class WorkService extends EntityService<WorkRepository, Work> {
	@Autowired
	WorkRepository wr;

	@Override
	public Work create(Work e) {
		return wr.create(e);
	}

	@Override
	public Work read(Long id) {
		return wr.read(id);
	}

	@Override
	public List<Work> getAll() {
		return wr.getAll();
	}

	@Override
	public Work update(Work e) {
		return wr.update(e);
	}

	@Override
	public void delete(long id) {
		wr.delete(id);
	}
}
