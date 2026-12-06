package com.tinbrains.backend.models.converters;

import java.util.ArrayList;

import com.tinbrains.backend.models.Work;
import com.tinbrains.backend.models.DTOs.WorkDTO;

public class WorkConverter extends EntityConverter<Work, WorkDTO> {

	AuthorConverter ac = new AuthorConverter();
	PublicationConverter pc = new PublicationConverter();
	WorkReferenceConverter wc = new WorkReferenceConverter();
	WorkFileConverter wfc = new WorkFileConverter();
	SubjectConverter sc = new SubjectConverter();

	@Override
	public Work toEntity(WorkDTO dto) {
		Work work = new Work();
		work.setId(dto.getId());
		work.setTitle(dto.getTitle());
		work.setDescription(dto.getDescription());
		work.setExternalId(dto.getExternalId());
		work.setSource(dto.getSource());
		work.setSourceUrl(dto.getSourceUrl());
		work.setAuthor(ac.toEntity(dto.getAuthor()));
		work.setPublication(pc.toEntity(dto.getPublication()));
		work.setWorkReference(wc.toEntity(dto.getWorkReference()));
		work.setWorkFile(wfc.toEntity(dto.getWorkFile()));
		work.setSubject(sc.toEntity(dto.getSubject()));

		return work;
	}

	@Override
	public WorkDTO toDTO(Work entity) {
		WorkDTO dto = new WorkDTO();
		dto.setId(entity.getId());
		dto.setTitle(entity.getTitle());
		dto.setDescription(entity.getDescription());
		dto.setExternalId(entity.getExternalId());
		dto.setSource(entity.getSource());
		dto.setSourceUrl(entity.getSourceUrl());
		dto.setAuthor(ac.toDTO(entity.getAuthor()));
		dto.setPublication(pc.toDTO(entity.getPublication()));
		dto.setWorkReference(wc.toDTO(entity.getWorkReference()));
		dto.setWorkFile(wfc.toDTO(entity.getWorkFile()));
		dto.setSubject(sc.toDTO(entity.getSubject()));
		
		return dto;
	}

	@Override
	public Iterable<Work> toEntity(Iterable<WorkDTO> dtos) {
		Iterable<Work> works = new ArrayList<>();
		for (WorkDTO dto : dtos) {
			Work work = toEntity(dto);
			((ArrayList<Work>) works).add(work);
		}
		return works;
	}

	@Override
	public Iterable<WorkDTO> toDTO(Iterable<Work> entities) {
		Iterable<WorkDTO> dtos = new ArrayList<>();
		for (Work entity : entities) {
			WorkDTO dto = toDTO(entity);
			((ArrayList<WorkDTO>) dtos).add(dto);
		}
		return dtos;
	}

}
