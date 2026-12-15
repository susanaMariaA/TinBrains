package com.tinbrains.backend.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.tinbrains.backend.models.Work;
import com.tinbrains.backend.models.enums.WorkType;
import com.tinbrains.backend.repositories.WorkRepository;

import jakarta.persistence.EntityNotFoundException;

class WorkServiceTest {
	@Mock
	@ExtendWith(MockitoExtension.class)
	private WorkRepository repository;

	@InjectMocks
	private WorkService service;

	private Work mockWork;
	// private WorkDTO mockWorkDTO;
	Long id = 1L;

	@BeforeEach
	void setup() {

		mockWork = new Work("Test Work", "A sample abstract", "A sample description",
				LocalDateTime.of(2024, 1, 15, 0, 0), "en", "Test source", "work-123", "https://example.com/work",
				LocalDateTime.now(), LocalDateTime.now(), WorkType.ARTICLE, new ArrayList<>(), // authors
				null, // publication
				new ArrayList<>(), // references
				new ArrayList<>(), // files
				new ArrayList<>(), // subjects
				"10.1234/example", null // ISBN
		);
	}

	@Test
	void returnWorkWhenFound() {
		// findById
		when(repository.findById(id)).thenReturn(Optional.of(mockWork));
		Work actual = service.read(id);
		assertSame(mockWork, actual);
	}

	@Test
	void readThrowsWhenWorkIsMissing() {
		Long id = 99L;
		when(repository.findById(id)).thenReturn(Optional.empty());
		assertThrows(EntityNotFoundException.class, () -> service.read(id));
	}

	@Test
	void idCannotBeChanged() {
		Long requestedId = 1L;
		Work incoming = new Work();
		incoming.setId(2L);

		when(repository.findById(requestedId)).thenReturn(Optional.of(new Work()));
		when(repository.save(any(Work.class))).thenAnswer(invocation -> invocation.getArgument(0));
		
		Work result= service.update(incoming, requestedId);
		assertEquals(requestedId, result.getId());
	}

	 @Test
	    void updateSetsIdAndSavesWork() {
	        Long id = 1L;
	        Work updated = new Work();

	        when(repository.findById(id)).thenReturn(Optional.of(new Work()));
	        when(repository.save(any(Work.class)))
	                .thenAnswer(invocation -> invocation.getArgument(0));

	        Work result = service.update(updated, id);

	        assertEquals(id, result.getId());
	        verify(repository).save(updated);
	    }
	 
	 @Test
	 void updateThrowsWhenWorkIsMissing() {
		 Long id=99L;
		 when(repository.findById(id)).thenReturn(Optional.empty());
		 
		 assertThrows(EntityNotFoundException.class, ()->service.update(new Work(), id));
		 
		 verify(repository, never()).save(any(Work.class));
	 }
	 
	 @Test
	 void deleteUsesRepositoryDeleteById() {
		 Long id=1L;
		 service.delete(id);
		 verify(repository).deleteById(id);
	 }
}
