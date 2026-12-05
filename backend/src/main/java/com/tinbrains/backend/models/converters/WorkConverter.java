package com.tinbrains.backend.models.converters;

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

		return null;
	}

	@Override
	public WorkDTO toDTO(Work entity) {
		return null;
	}

	@Override
	public Iterable<Work> toEntity(Iterable<WorkDTO> dtos) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Iterable<WorkDTO> toDTO(Iterable<Work> entities) {
		// TODO Auto-generated method stub
		return null;
	}

}
