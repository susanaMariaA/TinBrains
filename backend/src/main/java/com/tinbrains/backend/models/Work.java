package com.tinbrains.backend.models;

import java.time.LocalDateTime;
import java.util.List;

import com.tinbrains.backend.models.enums.WorkType;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "works") 
public class Work extends _Entity {
	private String title;
	private String _abstract;
	private String description;
	private LocalDateTime publicationDate;
	private String language;
	private String source; /* Originating database or platform */
	private String externalId; /* Identifier in the external platform */
	private String sourceUrl; /* Original external URL */
	private LocalDateTime createdAt;
	private LocalDateTime updatedAt;

	/* Relationships */
	@Enumerated(EnumType.STRING)
	private WorkType workType; /* Type of resource */

	@ManyToMany(cascade = { CascadeType.PERSIST, CascadeType.MERGE })
	@JoinTable(name = "work_authors", joinColumns = @JoinColumn(name = "work_id"), inverseJoinColumns = @JoinColumn(name = "author_id"))
	private List<Author> authors;
	@ManyToOne(cascade = { CascadeType.PERSIST, CascadeType.MERGE })
	@JoinColumn(name = "publication_id")
	private Publication publication; /*
										 * Journal, conference, publisher, or other publication context, where
										 * applicable
										 */
	@OneToMany(mappedBy = "work", cascade = CascadeType.ALL)
	private List<WorkReference> references;
	@OneToMany(mappedBy = "work", cascade = CascadeType.ALL)
	private List<WorkFile> files;
	@ManyToMany(cascade = { CascadeType.PERSIST, CascadeType.MERGE })
	@JoinTable(name = "work_subjects", joinColumns = @JoinColumn(name = "work_id"), inverseJoinColumns = @JoinColumn(name = "subject_id"))
	private List<_Subject> subjects;

	/* Optional fields */
	private String doi;
	private String isbn;

	public Work() {
		super();
	}

	public Work(String title, String _abstract, String description, LocalDateTime publicationDate, String language,
			String source, String externalId, String sourceUrl, LocalDateTime createdAt, LocalDateTime updatedAt,
			WorkType workType, List<Author> authors, Publication publication, List<WorkReference> references,
			List<WorkFile> files, List<_Subject> subjects, String doi, String isbn) {

		super();

		this.title = title;
		this._abstract = _abstract;
		this.description = description;
		this.publicationDate = publicationDate;
		this.language = language;
		this.source = source;
		this.externalId = externalId;
		this.sourceUrl = sourceUrl;
		this.createdAt = createdAt;
		this.updatedAt = updatedAt;
		this.workType = workType;
		this.authors = authors;
		this.publication = publication;
		setReferences(references);
		setFiles(files);
		this.subjects = subjects;

		this.doi = doi;
		this.isbn = isbn;
	}

	/* Getters and setters */

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String get_Abstract() {
		return _abstract;
	}

	public void set_Abstract(String _abstract) {
		this._abstract = _abstract;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public LocalDateTime getPublicationDate() {
		return publicationDate;
	}

	public void setPublicationDate(LocalDateTime publicationDate) {
		this.publicationDate = publicationDate;
	}

	public String getLanguage() {
		return language;
	}

	public void setLanguage(String language) {
		this.language = language;
	}

	public String getSource() {
		return source;
	}

	public void setSource(String source) {
		this.source = source;
	}

	public String getExternalId() {
		return externalId;
	}

	public void setExternalId(String externalId) {
		this.externalId = externalId;
	}

	public String getSourceUrl() {
		return sourceUrl;
	}

	public void setSourceUrl(String sourceUrl) {
		this.sourceUrl = sourceUrl;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}

	public void setUpdatedAt(LocalDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}

	public WorkType getWorkType() {
		return workType;
	}

	public void setWorkType(WorkType workType) {
		this.workType = workType;
	}

	public List<Author> getAuthors() {
		return authors;
	}

	public void setAuthors(List<Author> authors) {
		this.authors = authors;
	}

	public Publication getPublication() {
		return publication;
	}

	public void setPublication(Publication publication) {
		this.publication = publication;
	}

	public List<WorkReference> getReferences() {
		return references;
	}

	public void setReferences(List<WorkReference> references) {
		this.references = references;
		if (references != null) {
			references.forEach(reference -> reference.setWork(this));
		}
	}

	public List<WorkFile> getFiles() {
		return files;
	}

	public void setFiles(List<WorkFile> files) {
		this.files = files;
		if (files != null) {
			files.forEach(file -> file.setWork(this));
		}
	}

	public List<_Subject> getSubjects() {
		return subjects;
	}

	public void setSubjects(List<_Subject> subjects) {
		this.subjects = subjects;
	}

	public String getDoi() {
		return doi;
	}

	public void setDoi(String doi) {
		this.doi = doi;
	}

	public String getIsbn() {
		return isbn;
	}

	public void setIsbn(String isbn) {
		this.isbn = isbn;
	}
}
