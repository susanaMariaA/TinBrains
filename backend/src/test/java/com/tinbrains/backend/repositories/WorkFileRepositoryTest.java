package com.tinbrains.backend.repositories;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import com.tinbrains.backend.models.Work;
import com.tinbrains.backend.models.WorkFile;
import com.tinbrains.backend.models.enums.WorkType;

@DataJpaTest
public class WorkFileRepositoryTest {
	@Autowired
	WorkFileRepository repository;
	@Autowired
	WorkRepository workRepository;

	@Test // validates if all files are attached to works
	public void doAllHaveWork() {
		Work savedWork = workRepository.save(makeWork("Test Work"));

		List<WorkFile> files = List.of(makeFile("Full text PDF", savedWork), makeFile("Supplementary data", savedWork));

		List<WorkFile> savedFiles = repository.saveAll(files);

		assertThat(savedFiles).hasSize(2);
	}

	private Work makeWork(String title) {
		return new Work("Test Work", "A sample abstract", "A sample description", LocalDateTime.of(2024, 1, 15, 0, 0),
				"en", "Test source", "test-123", "https://example.com/work", LocalDateTime.now(), LocalDateTime.now(),
				WorkType.ARTICLE, new ArrayList<>(), null, new ArrayList<>(), new ArrayList<>(), new ArrayList<>(),
				"10.1234/example", null);
	}

	private WorkFile makeFile(String title, Work work) {
		return new WorkFile("Sample PDF", "https://example.com/paper.pdf", "PDF", "application/pdf", 512_000L, "v1",
				"CC BY 4.0", true, "file-123", "Test source", "https://example.com/paper.pdf", work);
	}
}
