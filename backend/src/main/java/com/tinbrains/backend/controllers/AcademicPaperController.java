package com.tinbrains.backend.controllers;

import com.tinbrains.backend.models.AcademicPaper;
import com.tinbrains.backend.models.DTOs.AcademicPaperDTO;
import com.tinbrains.backend.models.converters.AcademicPaperConverter;
import com.tinbrains.backend.repositories.AcademicPaperRepository;
import com.tinbrains.backend.services.AcademicPaperService;

public class AcademicPaperController extends EntityController<AcademicPaperService, AcademicPaperRepository, AcademicPaperConverter, AcademicPaper, AcademicPaperDTO> {

	public AcademicPaperController(AcademicPaperService service, AcademicPaperConverter converter) {
		super(service, converter);
	}

	@Override
	public AcademicPaperDTO create(AcademicPaperDTO entity) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Iterable<AcademicPaperDTO> getAll() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public AcademicPaperDTO read(long id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public AcademicPaperDTO update(AcademicPaperDTO entity) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void delete(long id) {
		// TODO Auto-generated method stub
		
	}

}
