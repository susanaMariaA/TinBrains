package com.tinbrains.backend.models.DTOs;

import java.time.LocalDateTime;

import com.tinbrains.backend.models.enums.WorkType;

public class WorkDTO extends EntityDTO {
	private String title;
	private String _abstract;
	private String description;
	private LocalDateTime publicationDate;
	private String language;
	private String source;
	private String externalId;
	private String sourceUrl;
	private LocalDateTime createdAt;
	private LocalDateTime updatedAt;

	/*RELAÇÕES*/
	private WorkType workType;
	private AuthorDTO author;
	private PublicationDTO publication;
	private WorkReferenceDTO workReference;
	private WorkFileDTO workFile; 
	private SubjectDTO subject;

	/*opcionais*/
	private String doi;
	private String isbn;
	
	public WorkDTO() {
		super();
	}
	
	public WorkDTO(String title, String _abstract, String description, LocalDateTime publicationDate, String language,
			String source, String externalId, String sourceUrl, LocalDateTime createdAt, LocalDateTime updatedAt,
			WorkType workType, AuthorDTO author, PublicationDTO publication, WorkReferenceDTO workReference, WorkFileDTO workFile,
			SubjectDTO subject, String doi, String isbn) {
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
		this.author = author;
		this.publication = publication;
		this.workReference = workReference;
		this.workFile = workFile;
		this.subject = subject;
		this.doi = doi;
		this.isbn = isbn;
	}
	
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
	public AuthorDTO getAuthor() {
		return author;
	}
	public void setAuthor(AuthorDTO author) {
		this.author = author;
	}
	public PublicationDTO getPublication() {
		return publication;
	}
	public void setPublication(PublicationDTO publication) {
		this.publication = publication;
	}
	public WorkReferenceDTO getWorkReference() {
		return workReference;
	}
	public void setWorkReference(WorkReferenceDTO workReference) {
		this.workReference = workReference;
	}
	public WorkFileDTO getWorkFile() {
		return workFile;
	}
	public void setWorkFile(WorkFileDTO workFile) {
		this.workFile = workFile;
	}
	public SubjectDTO getSubject() {
		return subject;
	}
	public void setSubject(SubjectDTO subject) {
		this.subject = subject;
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
