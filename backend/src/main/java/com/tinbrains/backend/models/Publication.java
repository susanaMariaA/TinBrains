package com.tinbrains.backend.models;

import java.util.List;

import com.tinbrains.backend.models.enums.PublicationType;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;

@Entity
public class Publication extends _Entity {
	private String title;

	@Enumerated(EnumType.STRING)
	private PublicationType type;
	@ElementCollection
	@CollectionTable(name = "publication_issns", joinColumns = @JoinColumn(name = "publication_id"))
	@Column(name = "issn")
	private List<String> issn; /* ISSN identifiers - International Standard Serial Number */
	private String issnl; /*
							 * ISSNL identifier - International Standard Serial Number for the electronic
							 * version of a serial publication
							 */
	private String publisher;
	private String description;
	private String homepageUrl; /* URL of the publication's homepage */
	private Boolean isOpenAccess; /*
									 * Indicates whether the publication is open access or not. Open access
									 * publications are freely available to the public without subscription or
									 * payment.
									 */
	private String externalId;
	private String source;
	private String externalUrl;

	public Publication() {
		super();
	}

	public Publication(String title, PublicationType type, List<String> issn, String issnl, String publisher,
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

	public Boolean getIsOpenAccess() {
		return isOpenAccess;
	}

	public void setIsOpenAccess(Boolean isOpenAccess) {
		this.isOpenAccess = isOpenAccess;
	}

}
