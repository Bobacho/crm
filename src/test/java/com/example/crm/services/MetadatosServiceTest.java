package com.example.crm.services;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

import com.example.crm.TestConfig;
import com.example.crm.dummy.DummyDataMetadatos;
import com.example.crm.models.Metadatos;
import com.example.crm.repositories.MetadatosRepository;

@SpringBootTest
@Import(TestConfig.class)
public class MetadatosServiceTest {

	@Autowired
	private MetadatosService service;
	@Autowired
	private MetadatosRepository repository;

	@Test
	void testPaginacion() {
		Pageable pageable = PageRequest.of(0, 10);
		for (int i = 0; i < 15; i++) {
			repository.save(DummyDataMetadatos.create());
		}
		List<Metadatos> page = service.getAll(pageable, Optional.of(-1));
		org.junit.jupiter.api.Assertions.assertTrue(page.size() <= 10);
	}
}
