package com.tinbrains.backend.models.converters;

import org.springframework.stereotype.Component;

import java.util.List;

import java.util.ArrayList;

import com.tinbrains.backend.models.Publication;
import com.tinbrains.backend.models.DTOs.PublicationDTO;

@Component
public class PublicationConverter extends EntityConverter<Publication, PublicationDTO> {

	@Override
	public List<Publication> toEntity(List<PublicationDTO> dtos) {
		List<Publication> publications = new ArrayList<>();
		for (PublicationDTO dto : dtos) {
			publications.add(toEntity(dto));
		}
		return publications;
	}

	@Override
	public List<PublicationDTO> toDTO(List<Publication> entities) {
		List<PublicationDTO> dtos = new ArrayList<>();
		for (Publication entity : entities) {
			dtos.add(toDTO(entity));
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
