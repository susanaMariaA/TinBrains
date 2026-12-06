package com.tinbrains.backend.models.converters;

import java.util.ArrayList;

import com.tinbrains.backend.models._Subject;
import com.tinbrains.backend.models.DTOs.SubjectDTO;

public class SubjectConverter extends EntityConverter<_Subject, SubjectDTO> {

	@Override
	public _Subject toEntity(SubjectDTO dto) {
		_Subject entity = new _Subject();
		entity.setId(dto.getId());
		entity.setName(dto.getName());
		entity.setDescription(dto.getDescription());
		entity.setExternalId(dto.getExternalId());
		entity.setSource(dto.getSource());
		entity.setExternalUrl(dto.getExternalUrl());
		return entity;
	}

	@Override
	public SubjectDTO toDTO(_Subject entity) {
		SubjectDTO dto = new SubjectDTO();
		dto.setId(entity.getId());
		dto.setName(entity.getName());
		dto.setDescription(entity.getDescription());
		dto.setExternalId(entity.getExternalId());
		dto.setSource(entity.getSource());
		dto.setExternalUrl(entity.getExternalUrl());
		return dto;
	}

	@Override
	public Iterable<_Subject> toEntity(Iterable<SubjectDTO> dtos) {
		Iterable<_Subject> subjects = new ArrayList<>();
		for (SubjectDTO dto : dtos) {
			_Subject subject = toEntity(dto);
			((ArrayList<_Subject>) subjects).add(subject);
		}
		return subjects;
	}

	@Override
	public Iterable<SubjectDTO> toDTO(Iterable<_Subject> entities) {
		Iterable<SubjectDTO> dtos = new ArrayList<>();
		for (_Subject entity : entities) {
			SubjectDTO dto = toDTO(entity);
			((ArrayList<SubjectDTO>) dtos).add(dto);
		}
		return dtos;
	}

}
