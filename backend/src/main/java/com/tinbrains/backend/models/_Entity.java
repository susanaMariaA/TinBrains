package com.tinbrains.backend.models;



public abstract class _Entity {

	
	private Long id;

	public Long getId() {
		return id;
	}

	public void setId(long id) {
		if (this.id != null || id <= 0) {
			throw new IllegalArgumentException("Este atributo não pode ser modificado");
		}
		this.id = id;
	}
}
