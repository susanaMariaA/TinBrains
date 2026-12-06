package com.tinbrains.backend.models.converters;

import java.util.ArrayList;

import com.tinbrains.backend.models.Publication;
import com.tinbrains.backend.models.DTOs.PublicationDTO;

public class PublicationConverter extends EntityConverter<Publication, PublicationDTO> {

	@Override
	public Iterable<Publication> toEntity(Iterable<PublicationDTO> dtos) {
		Iterable<Publication> publications = new ArrayList<>();
		for (PublicationDTO dto : dtos) {
			publications.iterator().next().setTitle(dto.getTitle());
			publications.iterator().next().setType(dto.getType());
			publications.iterator().next().setIssn(dto.getIssn());
			publications.iterator().next().setIssnl(dto.getIssnl());
			publications.iterator().next().setPublisher(dto.getPublisher());
			publications.iterator().next().setDescription(dto.getDescription());
			publications.iterator().next().setHomepageUrl(dto.getHomepageUrl());
			publications.iterator().next().setOpenAccess(dto.isOpenAccess());
			publications.iterator().next().setExternalId(dto.getExternalId());
			publications.iterator().next().setSource(dto.getSource());
			publications.iterator().next().setExternalUrl(dto.getExternalUrl());
		}
		return publications;
	}

	@Override
	public Iterable<PublicationDTO> toDTO(Iterable<Publication> entities) {
		Iterable<PublicationDTO> dtos = new ArrayList<>();
		for (Publication entity : entities) {
			dtos.iterator().next().setTitle(entity.getTitle());
			dtos.iterator().next().setType(entity.getType());
			dtos.iterator().next().setIssn(entity.getIssn());
			dtos.iterator().next().setIssnl(entity.getIssnl());
			dtos.iterator().next().setPublisher(entity.getPublisher());
			dtos.iterator().next().setDescription(entity.getDescription());
			dtos.iterator().next().setHomepageUrl(entity.getHomepageUrl());
			dtos.iterator().next().setOpenAccess(entity.isOpenAccess());
			dtos.iterator().next().setExternalId(entity.getExternalId());
			dtos.iterator().next().setSource(entity.getSource());
			dtos.iterator().next().setExternalUrl(entity.getExternalUrl());
		}
		return dtos;
	}

	@Override
	public Publication toEntity(PublicationDTO dto) {
		Publication publication = new Publication();
		publication.setTitle(dto.getTitle());
		publication.setType(dto.getType());
		publication.setIssn(dto.getIssn());
		publication.setIssnl(dto.getIssnl());
		publication.setPublisher(dto.getPublisher());
		publication.setDescription(dto.getDescription());
		publication.setHomepageUrl(dto.getHomepageUrl());
		publication.setOpenAccess(dto.isOpenAccess());
		publication.setExternalId(dto.getExternalId());
		publication.setSource(dto.getSource());
		publication.setExternalUrl(dto.getExternalUrl());
		return publication;
	}

	@Override
	public PublicationDTO toDTO(Publication entity) {
		PublicationDTO dto = new PublicationDTO();
		dto.setTitle(entity.getTitle());
		dto.setType(entity.getType());
		dto.setIssn(entity.getIssn());
		dto.setIssnl(entity.getIssnl());
		dto.setPublisher(entity.getPublisher());
		dto.setDescription(entity.getDescription());
		dto.setHomepageUrl(entity.getHomepageUrl());
		dto.setOpenAccess(entity.isOpenAccess());
		dto.setExternalId(entity.getExternalId());
		dto.setSource(entity.getSource());
		dto.setExternalUrl(entity.getExternalUrl());
		return dto;
	}

}
