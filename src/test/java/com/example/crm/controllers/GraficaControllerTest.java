package com.example.crm.controllers;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.asyncDispatch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.request;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import com.example.crm.services.GraficaService;

@SpringBootTest
@AutoConfigureMockMvc

public class GraficaControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@MockitoBean
	GraficaService service;

	@Test
	void testGetAll() throws Exception {
		MvcResult mockResult = mockMvc.perform(get("/graficas").contentType(MediaType.TEXT_HTML))
				.andExpect(status().isOk())
				.andExpect(request().asyncStarted()).andReturn();
		mockMvc.perform(asyncDispatch(mockResult))
				.andExpect(status().isOk())
				.andExpect(view().name("graficas/index"));
	}
}
