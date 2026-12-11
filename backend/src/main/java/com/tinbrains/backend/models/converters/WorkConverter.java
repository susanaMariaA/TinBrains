package com.tinbrains.backend.models.converters;

import org.springframework.stereotype.Component;

import java.util.List;

import java.util.ArrayList;

import com.tinbrains.backend.models.Work;
import com.tinbrains.backend.models.WorkFile;
import com.tinbrains.backend.models.WorkReference;
import com.tinbrains.backend.models.DTOs.WorkDTO;

@Component
public class WorkConverter extends EntityConverter<Work, WorkDTO> {

	AuthorConverter ac = new AuthorConverter();
	PublicationConverter pc = new PublicationConverter();
	WorkReferenceConverter wc = new WorkReferenceConverter();
	WorkFileConverter wfc = new WorkFileConverter();
	SubjectConverter sc = new SubjectConverter();

	@Override
	public Work toEntity(WorkDTO dto) {
		Work work = new Work();
		work.setTitle(dto.getTitle());
		work.set_Abstract(dto.get_abstract());
		work.setDescription(dto.getDescription());
		work.setPublicationDate(dto.getPublicationDate());
		work.setLanguage(dto.getLanguage());
		work.setExternalId(dto.getExternalId());
		work.setSource(dto.getSource());
		work.setSourceUrl(dto.getSourceUrl());
		work.setCreatedAt(dto.getCreatedAt());
		work.setUpdatedAt(dto.getUpdatedAt());
		work.setWorkType(dto.getWorkType());
		work.setAuthors(dto.getAuthors() == null ? new ArrayList<>() : ac.toEntity(dto.getAuthors()));
		work.setPublication(dto.getPublication() == null ? null : pc.toEntity(dto.getPublication()));
		List<WorkReference> references = dto.getReferences() == null
				? new ArrayList<>()
				: wc.toEntity(dto.getReferences());
		work.setReferences(references);
		List<WorkFile> files = dto.getFiles() == null ? new ArrayList<>() : wfc.toEntity(dto.getFiles());
		work.setFiles(files);
		work.setSubjects(dto.getSubjects() == null ? new ArrayList<>() : sc.toEntity(dto.getSubjects()));
		work.setDoi(dto.getDoi());
		work.setIsbn(dto.getIsbn());

		return work;
	}

	@Override
	public WorkDTO toDTO(Work entity) {
		WorkDTO dto = new WorkDTO();
		dto.setId(entity.getId());
		dto.setTitle(entity.getTitle());
		dto.set_abstract(entity.get_Abstract());
		dto.setDescription(entity.getDescription());
		dto.setPublicationDate(entity.getPublicationDate());
		dto.setLanguage(entity.getLanguage());
		dto.setExternalId(entity.getExternalId());
		dto.setSource(entity.getSource());
		dto.setSourceUrl(entity.getSourceUrl());
		dto.setCreatedAt(entity.getCreatedAt());
		dto.setUpdatedAt(entity.getUpdatedAt());
		dto.setWorkType(entity.getWorkType());
		dto.setAuthors(entity.getAuthors() == null ? new ArrayList<>() : ac.toDTO(entity.getAuthors()));
		dto.setPublication(entity.getPublication() == null ? null : pc.toDTO(entity.getPublication()));
		dto.setReferences(entity.getReferences() == null ? new ArrayList<>() : wc.toDTO(entity.getReferences()));
		dto.setFiles(entity.getFiles() == null ? new ArrayList<>() : wfc.toDTO(entity.getFiles()));
		dto.setSubjects(entity.getSubjects() == null ? new ArrayList<>() : sc.toDTO(entity.getSubjects()));
		dto.setDoi(entity.getDoi());
		dto.setIsbn(entity.getIsbn());
		
		return dto;
	}

	@Override
	public List<Work> toEntity(List<WorkDTO> dtos) {
		List<Work> works = new ArrayList<>();
		for (WorkDTO dto : dtos) {
			Work work = toEntity(dto);
			((ArrayList<Work>) works).add(work);
		}
		return works;
	}

	@Override
	public List<WorkDTO> toDTO(List<Work> entities) {
		List<WorkDTO> dtos = new ArrayList<>();
		for (Work entity : entities) {
			WorkDTO dto = toDTO(entity);
			((ArrayList<WorkDTO>) dtos).add(dto);
		}
		return dtos;
	}

}
