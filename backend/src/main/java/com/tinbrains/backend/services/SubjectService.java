package com.tinbrains.backend.services;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tinbrains.backend.models._Subject;
import com.tinbrains.backend.repositories.SubjectRepository;

@Service
public class SubjectService extends EntityService<SubjectRepository, _Subject>{
	@Autowired
	SubjectRepository repository;

	@Override
	public _Subject create(_Subject e) {
	return repository.create(e);
	}

	@Override
	public _Subject read(Long id) {
	return repository.read(id);
	}

	@Override
	public List<_Subject> getAll() {
		return repository.getAll();
	}

	@Override
	public _Subject update(_Subject e) {
		return repository.update(e);
	}

	@Override
	public void delete(long id) {
	repository.delete(id);
	}

}
