package com.tinbrains.backend.models;

import org.springframework.data.annotation.Id;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.MappedSuperclass;

@MappedSuperclass
public abstract class _Entity{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	protected Long id;
	
	public Long getId() {
		return id;
	}
	
	public void setId(Long id) {
		if (this.id != null || id <= 0) {
			throw new IllegalArgumentException("Este atributo não pode ser modificado");
		}
		this.id = id;
	}
}
