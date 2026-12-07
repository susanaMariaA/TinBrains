package com.tinbrains.backend.models.converters;

import org.springframework.stereotype.Component;

import java.util.List;

import java.util.ArrayList;

import com.tinbrains.backend.models.Author;
import com.tinbrains.backend.models.DTOs.AuthorDTO;

@Component
public class AuthorConverter extends EntityConverter<Author, AuthorDTO> {

	@Override
	public List<Author> toEntity(List<AuthorDTO> dtos) {
		List<Author> authors = new ArrayList<>();
		for (AuthorDTO dto : dtos) {
			Author author = toEntity(dto);
			((ArrayList<Author>) authors).add(author);
		}
		return authors;
	}

	@Override
	public List<AuthorDTO> toDTO(List<Author> entities) {
		List<AuthorDTO> dtos = new ArrayList<>();
		for (Author entity : entities) {
			AuthorDTO dto = toDTO(entity);
			((ArrayList<AuthorDTO>) dtos).add(dto);
		}
		return dtos;
	}

	@Override
	public Author toEntity(AuthorDTO dto) {
		Author entity = new Author();
		entity.setId(dto.getId());
		entity.setName(dto.getName());
		entity.setAltNames(dto.getAltNames());
		entity.setType(dto.getType());
		entity.setOrcid(dto.getOrcid());
		entity.setExternalId(dto.getExternalId());
		entity.setSource(dto.getSource());
		entity.setExternalUrl(dto.getExternalUrl());
		return entity;
	}

	@Override
	public AuthorDTO toDTO(Author entity) {
		AuthorDTO dto = new AuthorDTO();
		dto.setId(entity.getId());
		dto.setName(entity.getName());
		dto.setAltNames(entity.getAltNames());
		dto.setType(entity.getType());
		dto.setOrcid(entity.getOrcid());
		dto.setExternalId(entity.getExternalId());
		dto.setSource(entity.getSource());
		dto.setExternalUrl(entity.getExternalUrl());
		return dto;
	}
}
