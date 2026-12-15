package com.tinbrains.backend.controllers;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.tinbrains.backend.models.Work;
import com.tinbrains.backend.models.DTOs.WorkDTO;
import com.tinbrains.backend.models.converters.WorkConverter;
import com.tinbrains.backend.models.enums.WorkType;
import com.tinbrains.backend.services.WorkService;

import tools.jackson.databind.ObjectMapper;

@WebMvcTest(WorkController.class)
class WorkControllerTest {
	@Autowired
	private MockMvc mockMvc;

	@Autowired
	ObjectMapper objectMapper;

	@MockitoBean
	private WorkService service;

	@MockitoBean
	private WorkConverter converter;

	private WorkDTO dto;

	@BeforeEach
	void setup() {
		dto = new WorkDTO("Test Work", "A sample abstract", "A sample description", LocalDateTime.of(2024, 1, 15, 0, 0),
				"en", "Test source", "work-123", "https://example.com/work", LocalDateTime.now(), LocalDateTime.now(),
				WorkType.ARTICLE, new ArrayList<>(), // authors
				null, // publication
				new ArrayList<>(), // references
				new ArrayList<>(), // files
				new ArrayList<>(), // subjects
				"10.1234/example", null // ISBN
		);
	}

	@Test
	void createsAndValidatesWork() throws Exception {
		Work entity = new Work();
		when(converter.toEntity(any(WorkDTO.class))).thenReturn(entity);

		when(service.create(entity)).thenReturn(entity);
		when(converter.toDTO(entity)).thenReturn(dto);

		mockMvc.perform(
				post("/api/work").contentType(MediaType.APPLICATION_JSON).content(objectMapper.writeValueAsString(dto)))
				.andExpect(status().isCreated()).andExpect(jsonPath("$.title").value("Test Work"));
	}

	@Test
	void getsUserByIdAndReads() throws Exception {
		Work entity = new Work();
		dto.setId(1L);

		when(service.read(1L)).thenReturn(entity);
		when(converter.toDTO(entity)).thenReturn(dto);

		mockMvc.perform(get("/api/work/{id}", 1L).accept(MediaType.APPLICATION_JSON)).andExpect(status().isOk())
				.andExpect(jsonPath("$.id").value(1)).andExpect(jsonPath("$.title").value("Test Work"));
	}

	@Test
	void getsAllWorksAndReadsThem() throws Exception {
		Work work1 = new Work();
		Work work2 = new Work();
		WorkDTO dto1 = new WorkDTO();
		WorkDTO dto2 = new WorkDTO();

		when(service.getAll()).thenReturn(List.of(work1, work2));
		when(converter.toDTO(work1)).thenReturn(dto1);
		when(converter.toDTO(work2)).thenReturn(dto2);

		mockMvc.perform(get("/api/work").accept(MediaType.APPLICATION_JSON)).andExpect(status().isOk())
				.andExpect(jsonPath("$.length()").value(2)).andExpect(jsonPath("$[0].title").value(dto1.getTitle()))
				.andExpect(jsonPath("$[1].title").value(dto2.getTitle()));
	}

	@Test
	void getsUpdatesAndSavesWork() throws Exception {
		Long id = 1L;
		Work incoming = new Work();
		Work updated = new Work();
		dto.setId(id);

		when(converter.toEntity(any(WorkDTO.class))).thenReturn(incoming);
		when(service.update(incoming, id)).thenReturn(updated);
		when(converter.toDTO(updated)).thenReturn(dto);

		mockMvc.perform(put("/api/work/{id}", id).contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(dto))).andExpect(status().isOk())
				.andExpect(jsonPath("$.id").value(1)).andExpect(jsonPath("$.title").value("Test Work"));
	}

	@Test
	void deletesWork() throws Exception {
		Work entity = new Work();
		Long id = 1L;

		when(converter.toEntity(any(WorkDTO.class))).thenReturn(entity);
		doNothing().when(service).delete(id);

		mockMvc.perform(delete("/api/work/{id}", id).contentType(MediaType.APPLICATION_JSON))
				.andExpect(status().isNoContent());
		verify(service).delete(id);
	}
}
