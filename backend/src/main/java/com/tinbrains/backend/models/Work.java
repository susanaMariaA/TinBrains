package com.tinbrains.backend.models;

import java.time.LocalDateTime;
import java.util.List;

import com.tinbrains.backend.models.enums.WorkType;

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
	private WorkType workType; /* Type of resource */

	private List<Author> authors;

	private Publication publication; /*
										 * Journal, conference, publisher, or other publication context, where
										 * applicable
										 */
	private List<WorkReference> references;

	private List<WorkFile> files;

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
		this.references = references;
		this.files = files;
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
	}

	public List<WorkFile> getFiles() {
		return files;
	}

	public void setFiles(List<WorkFile> files) {
		this.files = files;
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
