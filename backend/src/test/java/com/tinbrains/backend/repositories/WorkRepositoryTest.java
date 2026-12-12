package com.tinbrains.backend.repositories;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import com.tinbrains.backend.models.Work;
import com.tinbrains.backend.models.enums.WorkType;

import jakarta.persistence.EntityManager;

@DataJpaTest
class WorkRepositoryTest {

	@Autowired
	private WorkRepository repository;

	@Test //Save a Work and verify it gets an ID.
	void savesWorkAndGeneratesId() {
		Work saved = repository.save(makeWork("work1"));

		assertNotNull(saved.getId());
		assertEquals("Test Work", saved.getTitle());
	}

	@Test //Load it by ID and verify its fields.
	void findsSavedWorkById() {
		Work saved = repository.save(makeWork("work2"));

		Work found = repository.findById(saved.getId()).orElseThrow();

		assertEquals(saved.getId(), found.getId());
		assertEquals("Test Work", found.getTitle());
	}
	
	@Test //Check findAll() returns it.
	void findAllWorks() {
		Work first = makeWork("work3");
		Work second = makeWork("work4");
		repository.saveAll(List.of(first, second));

		List<Work> works = repository.findAll();
		assertEquals(2, works.size());
	}
	
	@Autowired
	private EntityManager entityManager; //to flush/clear/reload persistence context

	@Test
	void updatesWork() {
	    Work saved = repository.save(makeWork("Original title"));
	    Long id = saved.getId();

	    saved.setTitle("Updated title");
	    repository.saveAndFlush(saved);
	    entityManager.clear();

	    Work reloaded = repository.findById(id).orElseThrow();
	    assertEquals("Updated title", reloaded.getTitle());
	}
	
	@Test
	void deletesWorkById() {
	    Work saved = repository.save(makeWork("Work to delete"));

	    repository.deleteById(saved.getId());

	    assertFalse(repository.existsById(saved.getId()));
	}
	
	@Test 
	void deleteAllWorks() {
		repository.deleteAllInBatch();
		List<Work> works = repository.findAll();
		assertEquals(0, works.size());
	}

	private Work makeWork(String title) {
		return new Work(
				"Test Work",
				"A sample abstract",
				"A sample description",
				LocalDateTime.of(2024, 1, 15, 0, 0),
				"en",
				"Test source",
				"test-123",
				"https://example.com/work",
				LocalDateTime.now(),
				LocalDateTime.now(),
				WorkType.ARTICLE,
				new ArrayList<>(),
				null,
				new ArrayList<>(),
				new ArrayList<>(),
				new ArrayList<>(),
				"10.1234/example",
				null);
	}
	
}
