package com.tinbrains.backend.models.converters;

import org.springframework.stereotype.Component;

import java.util.List;

import java.util.ArrayList;

import com.tinbrains.backend.models.WorkReference;
import com.tinbrains.backend.models.DTOs.WorkReferenceDTO;

@Component
public class WorkReferenceConverter extends EntityConverter<WorkReference, WorkReferenceDTO> {

	@Override
	public WorkReference toEntity(WorkReferenceDTO dto) {
		WorkReference entity = new WorkReference();
		entity.setId(dto.getId());
		entity.setOriginalCitation(dto.getOriginalCitation());
		entity.setDoi(dto.getDoi());
		entity.setExternalId(dto.getExternalId());
		entity.setSource(dto.getSource());
		entity.setReferenceOrder(dto.getReferenceOrder());
		entity.setCitingWorkId(dto.getCitingWorkId());
		entity.setCitedWorkId(dto.getCitedWorkId());
		return entity;
	}

	@Override
	public WorkReferenceDTO toDTO(WorkReference entity) {
		WorkReferenceDTO dto = new WorkReferenceDTO();
		dto.setId(entity.getId());
		dto.setOriginalCitation(entity.getOriginalCitation());
		dto.setDoi(entity.getDoi());
		dto.setExternalId(entity.getExternalId());
		dto.setSource(entity.getSource());
		dto.setReferenceOrder(entity.getReferenceOrder());
		dto.setCitingWorkId(entity.getCitingWorkId());
		dto.setCitedWorkId(entity.getCitedWorkId());
		return dto;
	}

	@Override
	public List<WorkReference> toEntity(List<WorkReferenceDTO> dtos) {
		List<WorkReference> workRefs = new ArrayList<>();
		for (WorkReferenceDTO dto : dtos) {
			workRefs.add(toEntity(dto));
		}
		return workRefs;
	}

	@Override
	public List<WorkReferenceDTO> toDTO(List<WorkReference> entities) {
		List<WorkReferenceDTO> workRefDTOs = new ArrayList<>();
		for (WorkReference entity : entities) {
			workRefDTOs.add(toDTO(entity));
		}
		return workRefDTOs;
	}
}
