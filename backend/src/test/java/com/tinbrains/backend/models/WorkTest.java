package com.tinbrains.backend.models;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.time.LocalDateTime;
import java.util.ArrayList;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import com.tinbrains.backend.models.enums.WorkType;
import com.tinbrains.backend.repositories.WorkRepository;

import jakarta.persistence.EntityManager;

@DataJpaTest
public class WorkTest {
	@Autowired
	private EntityManager entityManager;
	@Autowired
	private WorkRepository repository;

//	WorkReference reference = new WorkReference("Smith (2024), Example title", "10.5678/cited", "reference-123",
//			"Crossref", 1, null, // citedWorkId is a plain ID
//			work);
//
//	WorkFile file = new WorkFile("Full text PDF", "https://example.com/paper.pdf", "PDF", "application/pdf", 512_000L,
//			"v1", "CC BY 4.0", true, "file-123", "Test source", "https://example.com/paper.pdf", work);

	@Test
	void generatesAndPersistsWorkId() {
		Work saved = repository.saveAndFlush(makeWork("Test Work"));
		Long generatedId = saved.getId();
		
		assertNotNull(generatedId);
		
		entityManager.clear(); //detach cached entities
		Work reloaded= repository.findById(generatedId).orElseThrow();
		
		assertEquals(generatedId, reloaded.getId());

	}

//	@Test
//	public void setRef() {
//		work.setReferences(List.of(reference));
//		
//	}
//
//	@Test
//	public void setFile() {
//		work.setFiles(List.of(file));
//	}
	Work makeWork(String title) {
		return new Work("Test Work", "A sample abstract", "A sample description", LocalDateTime.of(2024, 1, 15, 0, 0),
				"en", "Test source", "work-123", "https://example.com/work", LocalDateTime.now(), LocalDateTime.now(),
				WorkType.ARTICLE, new ArrayList<>(), // authors
				null, // publication
				new ArrayList<>(), // references
				new ArrayList<>(), // files
				new ArrayList<>(), // subjects
				"10.1234/example", null // ISBN
		);
	}
}
