package com.example.crm.controllers;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.security.autoconfigure.SecurityAutoConfiguration;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.example.crm.TestConfig;
import com.example.crm.services.RecordService;

@SpringBootTest
@AutoConfigureMockMvc
public class RecordControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@MockitoBean
	private RecordService service;

	@Test
	void testGetAll() throws Exception {
		MvcResult mockResult = mockMvc.perform(get("/records").contentType(MediaType.TEXT_HTML))
				.andExpect(status().isOk())
				.andExpect(request().asyncStarted())
				.andReturn();
		mockMvc.perform(asyncDispatch(mockResult))
				.andExpect(status().isOk())
				.andExpect(view().name("records/index"));
	}
}
