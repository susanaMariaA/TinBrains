package com.tinbrains.backend.models.DTOs;

import java.util.List;

import com.tinbrains.backend.models.enums.PublicationType;

public class PublicationDTO extends EntityDTO {
	private String title;
	private PublicationType type;
	private List<String> issn;
	private String issnl;
	private String publisher;
	private String description;
	private String homepageUrl;
	private Boolean isOpenAccess;
	private String externalId;
	private String source;
	private String externalUrl;
	
	public PublicationDTO() {
		super();
	}
	
	public PublicationDTO(String title, PublicationType type, List<String> issn, String issnl, String publisher,
			String description, String homepageUrl, Boolean isOpenAccess, String externalId, String source,
			String externalUrl) {
		super();
		this.title = title;
		this.type = type;
		this.issn = issn;
		this.issnl = issnl;
		this.publisher = publisher;
		this.description = description;
		this.homepageUrl = homepageUrl;
		this.isOpenAccess = isOpenAccess;
		this.externalId = externalId;
		this.source = source;
		this.externalUrl = externalUrl;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public PublicationType getType() {
		return type;
	}

	public void setType(PublicationType type) {
		this.type = type;
	}

	public List<String> getIssn() {
		return issn;
	}

	public void setIssn(List<String> issn) {
		this.issn = issn;
	}

	public String getIssnl() {
		return issnl;
	}

	public void setIssnl(String issnl) {
		this.issnl = issnl;
	}

	public String getPublisher() {
		return publisher;
	}

	public void setPublisher(String publisher) {
		this.publisher = publisher;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getHomepageUrl() {
		return homepageUrl;
	}

	public void setHomepageUrl(String homepageUrl) {
		this.homepageUrl = homepageUrl;
	}

	public Boolean isOpenAccess() {
		return isOpenAccess;
	}

	public void setOpenAccess(Boolean isOpenAccess) {
		this.isOpenAccess = isOpenAccess;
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
