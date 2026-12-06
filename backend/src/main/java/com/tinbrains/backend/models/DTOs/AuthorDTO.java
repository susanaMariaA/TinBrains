package com.tinbrains.backend.models.DTOs;

import java.util.List;

import com.tinbrains.backend.models.enums.AuthorType;

public class AuthorDTO extends EntityDTO {
	private String name;
	private List<String> altNames;
	private AuthorType type;
	private String orcid;
	private String externalId;
	private String source;
	private String externalUrl;

	public AuthorDTO() {
		super();
	}

	public AuthorDTO(String name, List<String> altNames, AuthorType type, String orcid, String externalId, String source,
			String externalUrl) {
		super();
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public List<String> getAltNames() {
		return altNames;
	}

	public void setAltNames(List<String> altNames) {
		this.altNames = altNames;
	}

	public AuthorType getType() {
		return type;
	}

	public void setType(AuthorType type) {
		this.type = type;
	}

	public String getOrcid() {
		return orcid;
	}

	public void setOrcid(String orcid) {
		this.orcid = orcid;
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
}
