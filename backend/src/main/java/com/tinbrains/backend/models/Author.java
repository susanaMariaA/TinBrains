package com.tinbrains.backend.models;

import java.util.List;

import com.tinbrains.backend.models.enums.AuthorType;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;

@Entity
public class Author extends _Entity {
	private String name;
	@ManyToMany(mappedBy = "authors")
	private List<Work> works;
	@ElementCollection
	@CollectionTable(name = "author_alt_names", joinColumns = @JoinColumn(name = "author_id"))
	@Column(name = "alt_name")
	private List<String> altNames;
	@Enumerated(EnumType.STRING)
	private AuthorType type;
	private String orcid; /* ORCID identifier - Open Researcher and Contributor ID */
	private String externalId; /* External identifier - e.g. Scopus Author ID, ResearcherID, etc. */
	private String source; /* Source of the author information - e.g. Scopus, Web of Science, etc. */
	private String externalUrl; /* External URL - e.g. personal website, institutional profile, etc. */
	public Author() {
		super();
	}

	public Author(String name, List<String> altNames, AuthorType type, String orcid, String externalId, String source,
			String externalUrl, List<Work> works) {
		super();
		this.name = name;
		this.altNames = altNames;
		this.type = type;
		this.orcid = orcid;
		this.externalId = externalId;
		this.source = source;
		this.externalUrl = externalUrl;
		this.works=works;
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

	public List<Work> getWorks() {
		return works;
	}

	public void setWorks(List<Work> works) {
		this.works = works;
	}

}
