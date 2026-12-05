package com.tinbrains.backend.models.enums;

public enum WorkType {

	ARTICLE("Article"),
	BOOK("Book"),
	BOOK_CHAPTER("Book Chapter"),
	CONFERENCE_PAPER("Conference Paper"),
	DISSERTATION("Dissertation"),
	REPORT("Report"),
	THESIS("Thesis"),
	OTHER("Other");

	private final String displayName;

	WorkType(String displayName) {
		this.displayName = displayName;
	}

	public String getDisplayName() {
		return displayName;
	}
}
