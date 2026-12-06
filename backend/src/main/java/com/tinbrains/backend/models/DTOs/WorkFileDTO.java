package com.tinbrains.backend.models.DTOs;


public class WorkFileDTO extends EntityDTO {
	private String title;
	private String fileUrl;
	private String fileFormat;
	private String mimeType;
	private Long fileSize;
	private String version;
	private String license;
	private Boolean isOpenAccess;
	private String externalId;
	private String source;
	private String externalUrl;
	
	public WorkFileDTO() {
		super();
	}
	
	public WorkFileDTO(String title, String fileUrl, String fileFormat, String mimeType, Long fileSize,
			String version, String license, Boolean isOpenAccess, String externalId, String source,
			String externalUrl) {
		super();
		this.title = title;
		this.fileUrl = fileUrl;
		this.fileFormat = fileFormat;
		this.mimeType = mimeType;
		this.fileSize = fileSize;
		this.version = version;
		this.license = license;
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

	public String getFileUrl() {
		return fileUrl;
	}

	public void setFileUrl(String fileUrl) {
		this.fileUrl = fileUrl;
	}

	public String getFileFormat() {
		return fileFormat;
	}

	public void setFileFormat(String fileFormat) {
		this.fileFormat = fileFormat;
	}

	public String getMimeType() {
		return mimeType;
	}

	public void setMimeType(String mimeType) {
		this.mimeType = mimeType;
	}

	public Long getFileSize() {
		return fileSize;
	}

	public void setFileSize(Long fileSize) {
		this.fileSize = fileSize;
	}

	public String getVersion() {
		return version;
	}

	public void setVersion(String version) {
		this.version = version;
	}

	public String getLicense() {
		return license;
	}

	public void setLicense(String license) {
		this.license = license;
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
