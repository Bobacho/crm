package com.example.crm.controllers;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import java.util.Optional;
import java.util.List;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.request;

import com.example.crm.dummy.DummyDataOrganizacion;
import com.example.crm.services.OrganizacionService;

@SpringBootTest
@AutoConfigureMockMvc

public class OrganizacionControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@MockitoBean
	OrganizacionService service;

	@Test
	void testGetAll() throws Exception {
		MvcResult mockResult = mockMvc.perform(get("/organizacions").contentType(MediaType.TEXT_HTML))
				.andExpect(status().isOk())
				.andExpect(request().asyncStarted()).andReturn();
		mockMvc.perform(asyncDispatch(mockResult))
				.andExpect(status().isOk())
				.andExpect(view().name("organizacions/index"));
	}
}
