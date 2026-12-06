package com.tinbrains.backend.models.DTOs;

public class WorkReferenceDTO extends EntityDTO {
	private String originalCitation;
	private String doi;
	private String externalId;
	private String source;
	private Integer referenceOrder;
	private Long citingWorkId;
	private Long citedWorkId;

	public WorkReferenceDTO() {
		super();
	}

	public WorkReferenceDTO(String originalCitation, String doi, String externalId, String source,
			Integer referenceOrder, Long citingWorkId, Long citedWorkId) {
		super();
		this.originalCitation = originalCitation;
		this.doi = doi;
		this.externalId = externalId;
		this.source = source;
		this.referenceOrder = referenceOrder;
		this.citingWorkId=citingWorkId;
		this.citedWorkId=citedWorkId;
	}

	public String getOriginalCitation() {
		return originalCitation;
	}

	public void setOriginalCitation(String originalCitation) {
		this.originalCitation = originalCitation;
	}

	public String getDoi() {
		return doi;
	}

	public void setDoi(String doi) {
		this.doi = doi;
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

	public Integer getReferenceOrder() {
		return referenceOrder;
	}

	public void setReferenceOrder(Integer referenceOrder) {
	}

	public Long getCitingWorkId() {
		return citingWorkId;
	}

	public void setCitingWorkId(Long citingWorkId) {
		this.citingWorkId = citingWorkId;
	}

	public Long getCitedWorkId() {
		return citedWorkId;
	}

	public void setCitedWorkId(Long citedWorkId) {
		this.citedWorkId = citedWorkId;
	}
}
