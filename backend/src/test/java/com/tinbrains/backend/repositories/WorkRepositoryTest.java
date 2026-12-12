package com.tinbrains.backend.repositories;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.time.LocalDateTime;
import java.util.ArrayList;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import com.tinbrains.backend.models.Work;
import com.tinbrains.backend.models.enums.WorkType;

@DataJpaTest
class WorkRepositoryTest {

    @Autowired
    private WorkRepository repository;

    
//    - Load it by ID and verify its fields.
//    - Check findAll() returns it.
//    - Optionally, save a Work with a related entity, such as a WorkReference
    
    
    @Test //- Save a Work and verify it gets an ID.
    void savesWorkAndGeneratesId() {
        Work work = new Work(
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
            null
        );

        Work saved = repository.save(work);

        assertNotNull(saved.getId());
        assertEquals("Test Work", saved.getTitle());
    }
}
