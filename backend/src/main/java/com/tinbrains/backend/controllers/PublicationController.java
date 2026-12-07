package com.tinbrains.backend.controllers;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import com.tinbrains.backend.models.Publication;
import com.tinbrains.backend.models.DTOs.PublicationDTO;
import com.tinbrains.backend.models.converters.PublicationConverter;
import com.tinbrains.backend.repositories.PublicationRepository;
import com.tinbrains.backend.services.PublicationService;

@RestController
public class PublicationController extends
		EntityController<PublicationService, PublicationRepository, PublicationConverter, Publication, PublicationDTO> {

	@Autowired
	PublicationService ps;

	public PublicationController(PublicationService service, PublicationConverter converter) {
		super(service, converter);
	}

	@Override
	public PublicationDTO create(PublicationDTO entity) {
		ps.create(converter.toEntity(entity));
		return entity;
	}

	@Override
	public List<PublicationDTO> getAll() {
		List<Publication> publications = ps.getAll();
		return converter.toDTO(publications);
	}

	@Override
	public PublicationDTO read(long id) {
		Publication publication = ps.read(id);
		return converter.toDTO(publication);
	}

	@Override
	public PublicationDTO update(PublicationDTO entity) {
		ps.update(converter.toEntity(entity));
		return entity;
	}

	@Override
	public void delete(long id) {
		ps.delete(id);
	}
}
