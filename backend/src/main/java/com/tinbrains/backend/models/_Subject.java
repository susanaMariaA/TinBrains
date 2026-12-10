package com.tinbrains.backend.models;

import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class _Subject extends _Entity {
	private String name;
	private String description;
	private String externalId;
	private String source;
	private String externalUrl;

	@ManyToOne
	@JoinColumn(name = "work_id", nullable = false)
	private Work work;

	public _Subject() {
		super();
	}

	public _Subject(String name, String description, String externalId, String source, String externalUrl, Work work) {
		super();
		this.name = name;
		this.description = description;
		this.externalId = externalId;
		this.source = source;
		this.externalUrl = externalUrl;
		this.work=work;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getExternalId() {
		return externalId;
	}

	public void setExternalId(String externalId) {
		this.externalId = externalId;
	}

	public String getSource() {
		return source;
	}

	public void setSource(String source) {
		this.source = source;
	}

	public String getExternalUrl() {
		return externalUrl;
	}

	public void setExternalUrl(String externalUrl) {
		this.externalUrl = externalUrl;
	}

	public Work getWork() {
		return work;
	}

	public void setWork(Work work) {
		this.work = work;
	}
	
}
