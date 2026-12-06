package com.tinbrains.backend.models.converters;

import java.util.ArrayList;

import com.tinbrains.backend.models.WorkReference;
import com.tinbrains.backend.models.DTOs.WorkReferenceDTO;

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
	public Iterable<WorkReference> toEntity(Iterable<WorkReferenceDTO> dtos) {
		Iterable<WorkReference> workRefs = new ArrayList<>();
		for (WorkReferenceDTO dto : dtos) {
			workRefs.iterator().next().setId(dto.getId());
			workRefs.iterator().next().setOriginalCitation(dto.getOriginalCitation());
			workRefs.iterator().next().setDoi(dto.getDoi());
			workRefs.iterator().next().setExternalId(dto.getExternalId());
			workRefs.iterator().next().setSource(dto.getSource());
			workRefs.iterator().next().setReferenceOrder(dto.getReferenceOrder());
			workRefs.iterator().next().setCitingWorkId(dto.getCitingWorkId());
			workRefs.iterator().next().setCitedWorkId(dto.getCitedWorkId());
		}
		return workRefs;
	}

	@Override
	public Iterable<WorkReferenceDTO> toDTO(Iterable<WorkReference> entities) {
		Iterable<WorkReferenceDTO> workRefDTOs = new ArrayList<>();
		for (WorkReference entity : entities) {
			workRefDTOs.iterator().next().setId(entity.getId());
			workRefDTOs.iterator().next().setOriginalCitation(entity.getOriginalCitation());
			workRefDTOs.iterator().next().setDoi(entity.getDoi());
			workRefDTOs.iterator().next().setExternalId(entity.getExternalId());
			workRefDTOs.iterator().next().setSource(entity.getSource());
			workRefDTOs.iterator().next().setReferenceOrder(entity.getReferenceOrder());
			workRefDTOs.iterator().next().setCitingWorkId(entity.getCitingWorkId());
			workRefDTOs.iterator().next().setCitedWorkId(entity.getCitedWorkId());
		}
		return workRefDTOs;
	}
}
