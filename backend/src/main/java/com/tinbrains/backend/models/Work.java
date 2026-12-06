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

	/* RELAÇÕES */
	private WorkType workType;/* Type of resource */
	
	private Author author;
	private List<Author> authors;
	
	private Publication publication; /*
										 * journal, conference, publisher or other publication context, where applicable
										 */
	private WorkReference workReference; /* relationships with other cited works */
	private List<WorkReference> references;
	
	private WorkFile workFile; /* associated PDFs and other files */
	private List<WorkFile> files;
	
	private _Subject subject; /* academic disciplines or subject areas */
	private List<_Subject> subjects;

	/* opcionais */
	private String doi;
	private String isbn;

	public Work() {
		super();
	}

	public Work(String title, String _abstract, String description, LocalDateTime publicationDate, String language,
			String source, String externalId, String sourceUrl, LocalDateTime createdAt, LocalDateTime updatedAt,
			WorkType workType, List<Author> authors, Publication publication, List<WorkReference> references, List<WorkFile> files,
			List<_Subject> subjects, String doi, String isbn) {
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

	/* GETTERS E SETTERS */
	
	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String get_abstract() {
		return _abstract;
	}

	public void set_abstract(String _abstract) {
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

	public Author getAuthor() {
		return author;
	}

	public void setAuthor(Author author) {
		this.author = author;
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

	public WorkReference getWorkReference() {
		return workReference;
	}

	public void setWorkReference(WorkReference workReference) {
		this.workReference = workReference;
	}

	public List<WorkReference> getReferences() {
		return references;
	}

	public void setReferences(List<WorkReference> references) {
		this.references = references;
	}

	public WorkFile getWorkFile() {
		return workFile;
	}

	public void setWorkFile(WorkFile workFile) {
		this.workFile = workFile;
	}

	public List<WorkFile> getFiles() {
		return files;
	}

	public void setFiles(List<WorkFile> files) {
		this.files = files;
	}

	public _Subject getSubject() {
		return subject;
	}

	public void setSubject(_Subject subject) {
		this.subject = subject;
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
