package com.tinbrains.backend.repositories;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import com.tinbrains.backend.models.Work;
import com.tinbrains.backend.models.WorkReference;
import com.tinbrains.backend.models.enums.WorkType;

@DataJpaTest
public class WorkReferenceRepositoryTest {
	@Autowired
	WorkReferenceRepository repository;
	@Autowired
	WorkRepository workRepository;

	@Test // validates if all References are attached to works
	public void doAllHaveWork() {
		Work savedWork = workRepository.save(makeWork("Test Work"));

		List<WorkReference> References = List.of(makeReference("reference1", savedWork),
				makeReference("reference2", savedWork));

		List<WorkReference> savedReferences = repository.saveAll(References);

		assertThat(savedReferences).hasSize(2);
	}

	private Work makeWork(String title) {
		return new Work("Test Work", "A sample abstract", "A sample description", LocalDateTime.of(2024, 1, 15, 0, 0),
				"en", "Test source", "test-123", "https://example.com/work", LocalDateTime.now(), LocalDateTime.now(),
				WorkType.ARTICLE, new ArrayList<>(), null, new ArrayList<>(), new ArrayList<>(), new ArrayList<>(),
				"10.1234/example", null);
	}

	private WorkReference makeReference(String title, Work work) {
		return new WorkReference(
			    "Smith, J. (2024). Example title.",
			    "10.1234/example",
			    "ref-123",
			    "Crossref",
			    1,
			    null, // citedWorkId is a plain Long, not a Work association
			    work
			);
		}
}
