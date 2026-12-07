package com.tinbrains.backend.models.converters;

import org.springframework.stereotype.Component;

import java.util.List;

import java.util.ArrayList;

import com.tinbrains.backend.models.WorkFile;
import com.tinbrains.backend.models.DTOs.WorkFileDTO;

@Component
public class WorkFileConverter extends EntityConverter<WorkFile, WorkFileDTO> {

	@Override
	public List<WorkFile> toEntity(List<WorkFileDTO> dtos) {
		List<WorkFile> workFiles = new ArrayList<>();
		for (WorkFileDTO workFileDTO : dtos) {
			WorkFile workFile = new WorkFile();
			workFile.setTitle(workFileDTO.getTitle());
			workFile.setFileUrl(workFileDTO.getFileUrl());
			workFile.setFileFormat(workFileDTO.getFileFormat());
			workFile.setMimeType(workFileDTO.getMimeType());
			workFile.setFileSize(workFileDTO.getFileSize());
			workFile.setVersion(workFileDTO.getVersion());
			workFile.setLicense(workFileDTO.getLicense());
			workFile.setOpenAccess(workFileDTO.isOpenAccess());
			workFile.setExternalId(workFileDTO.getExternalId());
			workFile.setSource(workFileDTO.getSource());
			workFile.setExternalUrl(workFileDTO.getExternalUrl());
			
			((ArrayList<WorkFile>) workFiles).add(workFile);
		}
		return workFiles;
	}

	@Override
	public List<WorkFileDTO> toDTO(List<WorkFile> entities) {
		List<WorkFileDTO> workFileDTOs = new ArrayList<>();
		for (WorkFile workFile : entities) {
			WorkFileDTO workFileDTO = new WorkFileDTO();
			workFileDTO.setTitle(workFile.getTitle());
			workFileDTO.setFileUrl(workFile.getFileUrl());
			workFileDTO.setFileFormat(workFile.getFileFormat());
			workFileDTO.setMimeType(workFile.getMimeType());
			workFileDTO.setFileSize(workFile.getFileSize());
			workFileDTO.setVersion(workFile.getVersion());
			workFileDTO.setLicense(workFile.getLicense());
			workFileDTO.setOpenAccess(workFile.isOpenAccess());
			workFileDTO.setExternalId(workFile.getExternalId());
			workFileDTO.setSource(workFile.getSource());
			workFileDTO.setExternalUrl(workFile.getExternalUrl());

			((ArrayList<WorkFileDTO>) workFileDTOs).add(workFileDTO);
		}
		return workFileDTOs;
	}
	
	@Override
	public WorkFile toEntity(WorkFileDTO dto) {
		WorkFile workFile = new WorkFile();
		workFile.setTitle(dto.getTitle());
		workFile.setFileUrl(dto.getFileUrl());
		workFile.setFileFormat(dto.getFileFormat());
		workFile.setMimeType(dto.getMimeType());
		workFile.setFileSize(dto.getFileSize());
		workFile.setVersion(dto.getVersion());
		workFile.setLicense(dto.getLicense());
		workFile.setOpenAccess(dto.isOpenAccess());
		workFile.setExternalId(dto.getExternalId());
		workFile.setSource(dto.getSource());
		workFile.setExternalUrl(dto.getExternalUrl());

		return workFile;
	}
	
	@Override
	public WorkFileDTO toDTO(WorkFile entity) {
		WorkFileDTO workFileDTO = new WorkFileDTO();
		workFileDTO.setTitle(entity.getTitle());
		workFileDTO.setFileUrl(entity.getFileUrl());
		workFileDTO.setFileFormat(entity.getFileFormat());
		workFileDTO.setMimeType(entity.getMimeType());
		workFileDTO.setFileSize(entity.getFileSize());
		workFileDTO.setVersion(entity.getVersion());
		workFileDTO.setLicense(entity.getLicense());
		workFileDTO.setOpenAccess(entity.isOpenAccess());
		workFileDTO.setExternalId(entity.getExternalId());
		workFileDTO.setSource(entity.getSource());
		workFileDTO.setExternalUrl(entity.getExternalUrl());

		return workFileDTO;
	}
}
